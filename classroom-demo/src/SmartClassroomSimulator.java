import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Executes a classroom model (JSON generated from the .scdsl file) against a scenario
 * (JSON with the initial state and the events of the physical classroom).
 *
 * Each step: events change the environment, sensors read the environment, readings
 * update the digital state, rules are evaluated on the digital state, actions run.
 */
public class SmartClassroomSimulator {

	private static final List<String> SCENARIO_KEYS =
			List.of("time", "description", "occupancy", "temperature", "illuminance", "equipments");

	// Model: does not change during the simulation
	private final String classroomId;
	private final int capacity;
	private final List<Map<String, Object>> sensors;
	private final List<Map<String, Object>> rules = new ArrayList<>();
	private final int startTime;
	private final int endTime;
	private final int timeInterval;
	private final List<Map<String, Object>> events;

	// Physical classroom, driven by the events. Only the sensors read it.
	private final Map<String, Double> environment = new LinkedHashMap<>();

	// Digital twin: last valid sensor values and current device states
	private final Map<String, Double> state = new LinkedHashMap<>();
	private final Map<String, String> equipmentState = new LinkedHashMap<>();
	private final Map<String, String> equipmentMode = new LinkedHashMap<>();

	// Execution bookkeeping
	private final Map<String, Integer> nextReading = new LinkedHashMap<>();
	private final Map<Object, Integer> trueSince = new IdentityHashMap<>();
	private final Set<String> activeRules = new HashSet<>();
	private final List<String> log = new ArrayList<>();
	private final List<String> triggeredRules = new ArrayList<>();
	private int now;
	private int nextEvent = 0;

	public static void run(String modelPath, String eventsPath) throws Exception {
		try {
			SmartClassroomSimulator simulator =
					new SmartClassroomSimulator(readJson(modelPath), readJson(eventsPath));
			simulator.simulate();
			simulator.saveLog(eventsPath);
		} catch (IllegalArgumentException e) {
			System.err.println("ERROR: " + e.getMessage());
		}
	}

	// ---------------------------------------------------------------- loading

	private SmartClassroomSimulator(Map<String, Object> model, Map<String, Object> scenario) {
		Map<String, Object> simulation = object(model, "simulation");
		if (simulation == null) {
			throw new IllegalArgumentException("The model has no simulation block.");
		}
		classroomId = text(simulation, "classroomId");
		startTime = integer(simulation, "startTime");
		endTime = startTime + integer(simulation, "duration");
		timeInterval = integer(simulation, "timeInterval");
		if (endTime <= startTime || timeInterval <= 0) {
			throw new IllegalArgumentException("DC-15: duration and time interval must be positive.");
		}

		Map<String, Object> classroom = null;
		for (Map<String, Object> room : objects(model, "classrooms")) {
			if (classroomId.equals(text(room, "id"))) {
				classroom = room;
			}
		}
		if (classroom == null) {
			throw new IllegalArgumentException("Classroom " + classroomId + " is not defined in the model.");
		}
		capacity = integer(classroom, "capacity");
		sensors = objects(classroom, "sensors");
		for (Map<String, Object> sensor : sensors) {
			nextReading.put(text(sensor, "id"), startTime);
		}
		for (Map<String, Object> equipment : objects(classroom, "equipments")) {
			equipmentState.put(text(equipment, "id"), text(equipment, "state"));
			if (equipment.containsKey("mode")) {
				equipmentMode.put(text(equipment, "id"), text(equipment, "mode"));
			}
		}
		for (Map<String, Object> rule : objects(model, "automationRules")) {
			if (classroomId.equals(text(rule, "classroomId"))) {
				rules.add(rule);
			}
		}

		if (!classroomId.equals(text(scenario, "classroomId"))) {
			throw new IllegalArgumentException("The events file is for classroom " + text(scenario, "classroomId")
					+ ", but the model simulates " + classroomId + ".");
		}
		loadInitialState(object(scenario, "initialState"));
		events = objects(scenario, "events");
		events.sort((a, b) -> Integer.compare(minutes(a.get("time")), minutes(b.get("time"))));
	}

	private void loadInitialState(Map<String, Object> initial) {
		if (initial == null) {
			throw new IllegalArgumentException("The events file has no initialState.");
		}
		updateEnvironment(initial);
		state.putAll(environment);
		Double occupancy = state.get("OCCUPANCY");
		if (occupancy != null && !isValidOccupancy(occupancy)) {
			throw new IllegalArgumentException("DC-11: initial occupancy " + format("OCCUPANCY", occupancy)
					+ " is not an integer between 0 and " + capacity + ".");
		}
		// Optional: the scenario may start devices in a different state than the model
		for (Map<String, Object> equipment : objects(initial, "equipments")) {
			String id = text(equipment, "id");
			if (!equipmentState.containsKey(id)) {
				throw new IllegalArgumentException("Unknown equipment in initialState: " + id);
			}
			if (equipment.containsKey("state")) {
				equipmentState.put(id, text(equipment, "state"));
			}
			if (equipment.containsKey("mode") && equipmentMode.containsKey(id)) {
				equipmentMode.put(id, text(equipment, "mode"));
			}
		}
	}

	// ---------------------------------------------------------------- simulation loop

	private void simulate() {
		now = startTime;
		log("START", "classroom " + classroomId + ", capacity " + capacity + ", until " + clock(endTime)
				+ ", step " + timeInterval + " min");
		log("INITIAL", describeState());

		for (now = startTime; now <= endTime; now += timeInterval) {
			applyEvents();
			readSensors();
			evaluateRules();
		}

		now = endTime;
		if (nextEvent < events.size()) {
			log("WARNING", (events.size() - nextEvent) + " event(s) after the last step were not applied");
		}
		log("END", describeState());
		log("SUMMARY", triggeredRules.isEmpty() ? "no rule was triggered"
				: "triggered rules: " + String.join(", ", triggeredRules));
	}

	private void applyEvents() {
		while (nextEvent < events.size() && minutes(events.get(nextEvent).get("time")) <= now) {
			Map<String, Object> event = events.get(nextEvent++);
			updateEnvironment(event);
			if (event.get("description") != null) {
				log("EVENT", text(event, "description"));
			}
		}
	}

	// OR-01: every sensor produces a reading at its own measurement interval
	private void readSensors() {
		List<Map<String, Object>> readings = new ArrayList<>();
		List<String> parts = new ArrayList<>();
		for (Map<String, Object> sensor : sensors) {
			String id = text(sensor, "id");
			String variable = text(sensor, "type");
			Double value = environment.get(variable);
			if (now < nextReading.get(id) || value == null) {
				continue;
			}
			while (nextReading.get(id) <= now) {
				nextReading.put(id, nextReading.get(id) + integer(sensor, "measurementInterval"));
			}
			readings.add(sensor);
			parts.add(id + " " + variable + "=" + format(variable, value));
		}
		if (!parts.isEmpty()) {
			log("READING", String.join(", ", parts));
		}
		for (Map<String, Object> sensor : readings) {
			String variable = text(sensor, "type");
			updateState(text(sensor, "id"), variable, environment.get(variable));
		}
	}

	// OR-02: a reading updates the digital state. DC-11 is checked here, at runtime.
	private void updateState(String sensorId, String variable, double value) {
		if (variable.equals("OCCUPANCY") && !isValidOccupancy(value)) {
			log("DC-11", "reading of " + sensorId + " rejected: occupancy must be an integer between 0 and "
					+ capacity + ", state stays " + format(variable, state.get(variable)));
			return;
		}
		Double old = state.put(variable, value);
		if (old == null || old != value) {
			log("STATE", variable + " " + format(variable, old) + " -> " + format(variable, value));
		}
	}

	private boolean isValidOccupancy(double value) {
		return value >= 0 && value <= capacity && value == Math.rint(value);
	}

	// ---------------------------------------------------------------- rules

	// OR-03 and OR-04. A rule triggers once per period in which its conditions stay true.
	private void evaluateRules() {
		for (Map<String, Object> rule : rules) {
			String name = text(rule, "name");
			boolean satisfied = true;
			for (Map<String, Object> condition : objects(rule, "conditions")) {
				// & instead of &&: every condition must be evaluated to keep its timer up to date
				satisfied = satisfied & evaluate(condition, name);
			}
			if (!satisfied) {
				activeRules.remove(name);
			} else if (activeRules.add(name)) {
				log("RULE", name + " triggered: " + describeConditions(rule));
				triggeredRules.add(name + " at " + clock(now));
				for (Map<String, Object> action : objects(rule, "actions")) {
					execute(action);
				}
			}
		}
	}

	private boolean evaluate(Map<String, Object> condition, String ruleName) {
		switch (text(condition, "kind")) {
			case "COMPARISON":
				return compare(condition);
			case "AND":
				return evaluate(object(condition, "left"), ruleName) & evaluate(object(condition, "right"), ruleName);
			case "TEMPORAL":
				return evaluateTemporal(condition, ruleName);
			default:
				throw new IllegalArgumentException("Unknown condition kind: " + text(condition, "kind"));
		}
	}

	private boolean compare(Map<String, Object> condition) {
		Double actual = valueOf(text(condition, "variable"));
		if (actual == null) {
			return false; // never measured
		}
		double threshold = number(condition, "value");
		switch (text(condition, "operator")) {
			case "EQUAL": return Math.abs(actual - threshold) < 1e-9;
			case "GREATER_THAN": return actual > threshold;
			case "LESS_THAN": return actual < threshold;
			default: throw new IllegalArgumentException("Unknown operator: " + text(condition, "operator"));
		}
	}

	private Double valueOf(String variable) {
		if (variable.equals("OCCUPANCY_PERCENTAGE")) {
			Double occupancy = state.get("OCCUPANCY");
			return occupancy == null ? null : occupancy * 100.0 / capacity;
		}
		return state.get(variable);
	}

	// OR-05: the inner condition must stay true for the given simulation time
	private boolean evaluateTemporal(Map<String, Object> condition, String ruleName) {
		Map<String, Object> inner = object(condition, "condition");
		int duration = integer(condition, "durationMinutes");
		if (!evaluate(inner, ruleName)) {
			Integer since = trueSince.remove(condition);
			if (since != null && now - since < duration) {
				log("TIMER", ruleName + " reset: " + describe(inner) + " is no longer true");
			}
			return false;
		}
		if (!trueSince.containsKey(condition)) {
			trueSince.put(condition, now);
			log("TIMER", ruleName + " started: " + describe(inner) + " must stay true for " + duration + " min");
		}
		return now - trueSince.get(condition) >= duration;
	}

	// ---------------------------------------------------------------- actions

	private void execute(Map<String, Object> action) {
		String target = text(action, "targetEquipmentId");
		switch (text(action, "type")) {
			case "TURN_ON":
				change(equipmentState, target, "state", "ACTIVE");
				break;
			case "TURN_OFF":
				change(equipmentState, target, "state", "INACTIVE");
				break;
			case "SET_MODE":
				change(equipmentMode, target, "mode", text(action, "targetMode"));
				break;
			case "NOTIFY":
				log("NOTIFY", text(action, "targetNotificationService") + ": " + text(action, "message"));
				break;
			default:
				throw new IllegalArgumentException("Unknown action type: " + text(action, "type"));
		}
	}

	private void change(Map<String, String> values, String equipmentId, String property, String newValue) {
		if (!values.containsKey(equipmentId)) {
			throw new IllegalArgumentException("DC-13: " + equipmentId + " has no " + property + " in " + classroomId);
		}
		String old = values.put(equipmentId, newValue);
		log("ACTION", equipmentId + " " + property + (newValue.equals(old) ? " is already " + newValue
				: " " + old + " -> " + newValue));
	}

	// ---------------------------------------------------------------- logging (OR-06)

	private void log(String kind, String message) {
		String line = String.format(Locale.ROOT, "[%s] %-8s %s", clock(now), kind, message);
		log.add(line);
		System.out.println(line);
	}

	private void saveLog(String eventsPath) throws Exception {
		String name = Path.of(eventsPath).getFileName().toString().replaceAll("(_events)?\\.json$", "");
		Path file = Path.of("logs", name + "_log.txt");
		Files.createDirectories(file.getParent());
		Files.write(file, log);
		System.out.println("Log saved to " + file);
	}

	private String describeState() {
		List<String> parts = new ArrayList<>();
		state.forEach((variable, value) -> parts.add(variable + "=" + format(variable, value)));
		equipmentState.forEach((id, value) -> parts.add(
				id + "=" + value + (equipmentMode.containsKey(id) ? "/" + equipmentMode.get(id) : "")));
		return String.join(", ", parts);
	}

	private String describeConditions(Map<String, Object> rule) {
		List<String> parts = new ArrayList<>();
		for (Map<String, Object> condition : objects(rule, "conditions")) {
			parts.add(describe(condition));
		}
		return String.join(" AND ", parts);
	}

	private String describe(Map<String, Object> condition) {
		switch (text(condition, "kind")) {
			case "AND":
				return "(" + describe(object(condition, "left")) + " AND " + describe(object(condition, "right")) + ")";
			case "TEMPORAL":
				return describe(object(condition, "condition")) + " for " + integer(condition, "durationMinutes") + " min";
			default:
				String operator = text(condition, "operator");
				String symbol = operator.equals("EQUAL") ? "==" : operator.equals("GREATER_THAN") ? ">" : "<";
				return text(condition, "variable") + " " + symbol + " " + plain(number(condition, "value"));
		}
	}

	private String format(String variable, Double value) {
		if (value == null) {
			return "unknown";
		}
		switch (variable) {
			case "OCCUPANCY":
				return plain(value) + String.format(Locale.ROOT, " (%.1f%%)", value * 100.0 / capacity);
			case "TEMPERATURE": return plain(value) + " C";
			case "ILLUMINANCE": return plain(value) + " lux";
			default: return plain(value);
		}
	}

	private static String plain(double value) {
		return value == Math.rint(value) ? String.valueOf((long) value) : String.valueOf(value);
	}

	private static String clock(int minutes) {
		return String.format(Locale.ROOT, "%02d:%02d", minutes / 60 % 24, minutes % 60);
	}

	// ---------------------------------------------------------------- JSON helpers

	@SuppressWarnings("unchecked")
	private static Map<String, Object> readJson(String path) throws Exception {
		Path file = Path.of(path);
		if (!Files.exists(file)) {
			throw new IllegalArgumentException("File not found: " + file.toAbsolutePath());
		}
		Object json = JsonParser.parse(Files.readString(file));
		if (!(json instanceof Map)) {
			throw new IllegalArgumentException(path + " must contain a JSON object.");
		}
		return (Map<String, Object>) json;
	}

	/** Copies the measured variables of an event or of the initial state into the environment. */
	private void updateEnvironment(Map<String, Object> source) {
		for (String key : source.keySet()) {
			if (!SCENARIO_KEYS.contains(key)) {
				throw new IllegalArgumentException("Unknown key in the events file: " + key);
			}
		}
		for (String key : List.of("occupancy", "temperature", "illuminance")) {
			if (source.get(key) != null) {
				environment.put(key.toUpperCase(Locale.ROOT), number(source, key));
			}
		}
	}

	/** Accepts "09:30" as well as minutes since midnight (570). */
	private static int minutes(Object time) {
		if (time instanceof Double) {
			return ((Double) time).intValue();
		}
		if (time instanceof String && ((String) time).matches("\\d{1,2}:\\d{2}")) {
			String[] parts = ((String) time).split(":");
			return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
		}
		throw new IllegalArgumentException("Invalid event time: " + time);
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Object> object(Map<String, Object> source, String key) {
		return (Map<String, Object>) source.get(key);
	}

	@SuppressWarnings("unchecked")
	private static List<Map<String, Object>> objects(Map<String, Object> source, String key) {
		Object value = source.get(key);
		return value == null ? new ArrayList<>() : (List<Map<String, Object>>) value;
	}

	private static String text(Map<String, Object> source, String key) {
		return (String) source.get(key);
	}

	private static double number(Map<String, Object> source, String key) {
		Object value = source.get(key);
		if (!(value instanceof Double)) {
			throw new IllegalArgumentException("'" + key + "' must be a number, but is " + value);
		}
		return (Double) value;
	}

	private static int integer(Map<String, Object> source, String key) {
		return (int) number(source, key);
	}
}
