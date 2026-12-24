public class Run_eng101_valid {
	public static void main(String[] args) throws Exception {
		String modelPath = "src-gen/eng101_valid_model.json";
		String eventsPath = args.length > 0 ? args[0] : "events/eng101_valid_events.json";
		SmartClassroomSimulator.run(modelPath, eventsPath);
	}
}
