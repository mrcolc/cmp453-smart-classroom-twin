package cmp453.group12.classroom.dsl.generator;

import cmp453.group12.classroom.Action;
import cmp453.group12.classroom.ActionType;
import cmp453.group12.classroom.AndCondition;
import cmp453.group12.classroom.AutomationRule;
import cmp453.group12.classroom.Classroom;
import cmp453.group12.classroom.ComparisonCondition;
import cmp453.group12.classroom.ComparisonOperator;
import cmp453.group12.classroom.Condition;
import cmp453.group12.classroom.Course;
import cmp453.group12.classroom.DayOfWeek;
import cmp453.group12.classroom.Equipment;
import cmp453.group12.classroom.HVAC;
import cmp453.group12.classroom.HVACMode;
import cmp453.group12.classroom.Light;
import cmp453.group12.classroom.NotificationService;
import cmp453.group12.classroom.OperationalState;
import cmp453.group12.classroom.Projector;
import cmp453.group12.classroom.Schedule;
import cmp453.group12.classroom.Sensor;
import cmp453.group12.classroom.SensorType;
import cmp453.group12.classroom.Simulation;
import cmp453.group12.classroom.SmartClassroomSystem;
import cmp453.group12.classroom.StateVariable;
import cmp453.group12.classroom.TemporalCondition;
import java.util.Objects;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.xbase.lib.IterableExtensions;

@SuppressWarnings("all")
public class ClassroomDslGenerator extends AbstractGenerator {
  @Override
  public void doGenerate(final Resource resource, final IFileSystemAccess2 fsa, final IGeneratorContext context) {
    boolean _isEmpty = resource.getErrors().isEmpty();
    boolean _not = (!_isEmpty);
    if (_not) {
      return;
    }
    final EObject root = IterableExtensions.<EObject>head(resource.getContents());
    if ((!(root instanceof SmartClassroomSystem))) {
      return;
    }
    final SmartClassroomSystem system = ((SmartClassroomSystem) root);
    final String baseName = resource.getURI().trimFileExtension().lastSegment();
    final String safeName = baseName.replaceAll("[^a-zA-Z0-9_]", "_");
    final String jsonFileName = (baseName + "_model.json");
    final String runnerClassName = ("Run_" + safeName);
    fsa.generateFile(jsonFileName, this.generateJson(system));
    fsa.generateFile((runnerClassName + ".java"), this.generateRunner(runnerClassName, jsonFileName, baseName));
  }

  private CharSequence generateRunner(final String runnerClassName, final String jsonFileName, final String baseName) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("public class ");
    _builder.append(runnerClassName);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    _builder.append("public static void main(String[] args) throws Exception {");
    _builder.newLine();
    _builder.append("\t\t");
    _builder.append("String modelPath = \"src-gen/");
    _builder.append(jsonFileName, "\t\t");
    _builder.append("\";");
    _builder.newLineIfNotEmpty();
    _builder.append("\t\t");
    _builder.append("String eventsPath = args.length > 0 ? args[0] : \"events/");
    _builder.append(baseName, "\t\t");
    _builder.append("_events.json\";");
    _builder.newLineIfNotEmpty();
    _builder.append("\t\t");
    _builder.append("SmartClassroomSimulator.run(modelPath, eventsPath);");
    _builder.newLine();
    _builder.append("\t");
    _builder.append("}");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateJson(final SmartClassroomSystem sys) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"systemName\": \"");
    String _escape = this.escape(sys.getName());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"notificationService\": ");
    {
      NotificationService _notificationService = sys.getNotificationService();
      boolean _tripleNotEquals = (_notificationService != null);
      if (_tripleNotEquals) {
        _builder.append("\"");
        String _escape_1 = this.escape(sys.getNotificationService().getName());
        _builder.append(_escape_1, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"courses\": [");
    _builder.newLine();
    {
      EList<Course> _courses = sys.getCourses();
      boolean _hasElements = false;
      for(final Course c : _courses) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateCourse = this.generateCourse(c);
        _builder.append(_generateCourse, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"classrooms\": [");
    _builder.newLine();
    {
      EList<Classroom> _classrooms = sys.getClassrooms();
      boolean _hasElements_1 = false;
      for(final Classroom room : _classrooms) {
        if (!_hasElements_1) {
          _hasElements_1 = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateClassroom = this.generateClassroom(room);
        _builder.append(_generateClassroom, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"automationRules\": [");
    _builder.newLine();
    {
      EList<AutomationRule> _automationrules = sys.getAutomationrules();
      boolean _hasElements_2 = false;
      for(final AutomationRule r : _automationrules) {
        if (!_hasElements_2) {
          _hasElements_2 = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateRule = this.generateRule(r);
        _builder.append(_generateRule, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"simulation\": ");
    {
      Simulation _simulation = sys.getSimulation();
      boolean _tripleNotEquals_1 = (_simulation != null);
      if (_tripleNotEquals_1) {
        CharSequence _generateSimulation = this.generateSimulation(sys.getSimulation());
        _builder.append(_generateSimulation, "  ");
      } else {
        _builder.append("null");
      }
    }
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateCourse(final Course c) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"code\": \"");
    String _escape = this.escape(c.getCode());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"name\": \"");
    String _escape_1 = this.escape(c.getName());
    _builder.append(_escape_1, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"registeredStudents\": ");
    int _registeredStudents = c.getRegisteredStudents();
    _builder.append(_registeredStudents, "  ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateClassroom(final Classroom room) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"id\": \"");
    String _escape = this.escape(room.getId());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"name\": \"");
    String _escape_1 = this.escape(room.getName());
    _builder.append(_escape_1, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"capacity\": ");
    int _capacity = room.getCapacity();
    _builder.append(_capacity, "  ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"floor\": ");
    int _floor = room.getFloor();
    _builder.append(_floor, "  ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"equipments\": [");
    _builder.newLine();
    {
      EList<Equipment> _equipments = room.getEquipments();
      boolean _hasElements = false;
      for(final Equipment eq : _equipments) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateEquipment = this.generateEquipment(eq);
        _builder.append(_generateEquipment, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"sensors\": [");
    _builder.newLine();
    {
      EList<Sensor> _sensors = room.getSensors();
      boolean _hasElements_1 = false;
      for(final Sensor s : _sensors) {
        if (!_hasElements_1) {
          _hasElements_1 = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateSensor = this.generateSensor(s);
        _builder.append(_generateSensor, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"schedules\": [");
    _builder.newLine();
    {
      EList<Schedule> _schedules = room.getSchedules();
      boolean _hasElements_2 = false;
      for(final Schedule sc : _schedules) {
        if (!_hasElements_2) {
          _hasElements_2 = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateSchedule = this.generateSchedule(sc);
        _builder.append(_generateSchedule, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("]");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateEquipment(final Equipment eq) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"id\": \"");
    String _escape = this.escape(eq.getId());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"type\": \"");
    String _equipmentType = this.equipmentType(eq);
    _builder.append(_equipmentType, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"state\": \"");
    OperationalState _state = eq.getState();
    String _name = null;
    if (_state!=null) {
      _name=_state.name();
    }
    _builder.append(_name, "  ");
    _builder.append("\"");
    {
      if ((eq instanceof HVAC)) {
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        _builder.append("  ");
        _builder.append("\"mode\": \"");
        HVACMode _mode = ((HVAC)eq).getMode();
        String _name_1 = null;
        if (_mode!=null) {
          _name_1=_mode.name();
        }
        _builder.append(_name_1, "  ");
        _builder.append("\"");
      }
    }
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private String equipmentType(final Equipment eq) {
    String _switchResult = null;
    boolean _matched = false;
    if (eq instanceof Projector) {
      _matched=true;
      _switchResult = "PROJECTOR";
    }
    if (!_matched) {
      if (eq instanceof Light) {
        _matched=true;
        _switchResult = "LIGHT";
      }
    }
    if (!_matched) {
      if (eq instanceof HVAC) {
        _matched=true;
        _switchResult = "HVAC";
      }
    }
    if (!_matched) {
      _switchResult = eq.eClass().getName().toUpperCase();
    }
    return _switchResult;
  }

  private CharSequence generateSensor(final Sensor s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"id\": \"");
    String _escape = this.escape(s.getId());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"type\": \"");
    SensorType _type = s.getType();
    String _name = null;
    if (_type!=null) {
      _name=_type.name();
    }
    _builder.append(_name, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"measurementInterval\": ");
    int _measurementInterval = s.getMeasurementInterval();
    _builder.append(_measurementInterval, "  ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateSchedule(final Schedule sc) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"courseCode\": ");
    {
      if (((sc.getCourse() != null) && (!sc.getCourse().eIsProxy()))) {
        _builder.append("\"");
        String _escape = this.escape(sc.getCourse().getCode());
        _builder.append(_escape, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"day\": \"");
    DayOfWeek _day = sc.getDay();
    String _name = null;
    if (_day!=null) {
      _name=_day.name();
    }
    _builder.append(_name, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"startTime\": ");
    int _startTime = sc.getStartTime();
    _builder.append(_startTime, "  ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"endTime\": ");
    int _endTime = sc.getEndTime();
    _builder.append(_endTime, "  ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateRule(final AutomationRule r) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"name\": \"");
    String _escape = this.escape(r.getName());
    _builder.append(_escape, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"classroomId\": ");
    {
      if (((r.getClassroom() != null) && (!r.getClassroom().eIsProxy()))) {
        _builder.append("\"");
        String _escape_1 = this.escape(r.getClassroom().getId());
        _builder.append(_escape_1, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"conditions\": [");
    _builder.newLine();
    {
      EList<Condition> _conditions = r.getConditions();
      boolean _hasElements = false;
      for(final Condition cond : _conditions) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateCondition = this.generateCondition(cond);
        _builder.append(_generateCondition, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"actions\": [");
    _builder.newLine();
    {
      EList<Action> _actions = r.getActions();
      boolean _hasElements_1 = false;
      for(final Action act : _actions) {
        if (!_hasElements_1) {
          _hasElements_1 = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generateAction = this.generateAction(act);
        _builder.append(_generateAction, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("  ");
    _builder.append("]");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateCondition(final Condition cond) {
    CharSequence _switchResult = null;
    boolean _matched = false;
    if (cond instanceof ComparisonCondition) {
      _matched=true;
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("{");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("\"kind\": \"COMPARISON\",");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("\"variable\": \"");
      StateVariable _variable = ((ComparisonCondition)cond).getVariable();
      String _name = null;
      if (_variable!=null) {
        _name=_variable.name();
      }
      _builder.append(_name, "  ");
      _builder.append("\",");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("\"operator\": \"");
      ComparisonOperator _operator = ((ComparisonCondition)cond).getOperator();
      String _name_1 = null;
      if (_operator!=null) {
        _name_1=_operator.name();
      }
      _builder.append(_name_1, "  ");
      _builder.append("\",");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("\"value\": ");
      double _value = ((ComparisonCondition)cond).getValue();
      _builder.append(_value, "  ");
      _builder.newLineIfNotEmpty();
      _builder.append("}");
      _builder.newLine();
      _switchResult = _builder;
    }
    if (!_matched) {
      if (cond instanceof AndCondition) {
        _matched=true;
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("{");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("\"kind\": \"AND\",");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("\"left\": ");
        {
          Condition _left = ((AndCondition)cond).getLeft();
          boolean _tripleNotEquals = (_left != null);
          if (_tripleNotEquals) {
            CharSequence _generateCondition = this.generateCondition(((AndCondition)cond).getLeft());
            _builder.append(_generateCondition, "  ");
          } else {
            _builder.append("null");
          }
        }
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        _builder.append("  ");
        _builder.append("\"right\": ");
        {
          Condition _right = ((AndCondition)cond).getRight();
          boolean _tripleNotEquals_1 = (_right != null);
          if (_tripleNotEquals_1) {
            CharSequence _generateCondition_1 = this.generateCondition(((AndCondition)cond).getRight());
            _builder.append(_generateCondition_1, "  ");
          } else {
            _builder.append("null");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.append("}");
        _builder.newLine();
        _switchResult = _builder;
      }
    }
    if (!_matched) {
      if (cond instanceof TemporalCondition) {
        _matched=true;
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("{");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("\"kind\": \"TEMPORAL\",");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("\"durationMinutes\": ");
        int _durationMinutes = ((TemporalCondition)cond).getDurationMinutes();
        _builder.append(_durationMinutes, "  ");
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        _builder.append("  ");
        _builder.append("\"condition\": ");
        {
          Condition _condition = ((TemporalCondition)cond).getCondition();
          boolean _tripleNotEquals = (_condition != null);
          if (_tripleNotEquals) {
            CharSequence _generateCondition = this.generateCondition(((TemporalCondition)cond).getCondition());
            _builder.append(_generateCondition, "  ");
          } else {
            _builder.append("null");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.append("}");
        _builder.newLine();
        _switchResult = _builder;
      }
    }
    if (!_matched) {
      _switchResult = "null";
    }
    return _switchResult;
  }

  private CharSequence generateAction(final Action act) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"type\": \"");
    ActionType _type = act.getType();
    String _name = null;
    if (_type!=null) {
      _name=_type.name();
    }
    _builder.append(_name, "  ");
    _builder.append("\",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"targetEquipmentId\": ");
    {
      if (((act.getTargetEquipment() != null) && (!act.getTargetEquipment().eIsProxy()))) {
        _builder.append("\"");
        String _escape = this.escape(act.getTargetEquipment().getId());
        _builder.append(_escape, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"targetMode\": ");
    {
      if ((Objects.equals(act.getType(), ActionType.SET_MODE) && (act.getTargetMode() != null))) {
        _builder.append("\"");
        String _name_1 = act.getTargetMode().name();
        _builder.append(_name_1, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"targetNotificationService\": ");
    {
      if (((act.getTargetNotificationService() != null) && (!act.getTargetNotificationService().eIsProxy()))) {
        _builder.append("\"");
        String _escape_1 = this.escape(act.getTargetNotificationService().getName());
        _builder.append(_escape_1, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"message\": ");
    {
      String _message = act.getMessage();
      boolean _tripleNotEquals = (_message != null);
      if (_tripleNotEquals) {
        _builder.append("\"");
        String _escape_2 = this.escape(act.getMessage());
        _builder.append(_escape_2, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private CharSequence generateSimulation(final Simulation sim) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("\"classroomId\": ");
    {
      if (((sim.getClassroom() != null) && (!sim.getClassroom().eIsProxy()))) {
        _builder.append("\"");
        String _escape = this.escape(sim.getClassroom().getId());
        _builder.append(_escape, "  ");
        _builder.append("\"");
      } else {
        _builder.append("null");
      }
    }
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"startTime\": ");
    int _startTime = sim.getStartTime();
    _builder.append(_startTime, "  ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"duration\": ");
    int _duration = sim.getDuration();
    _builder.append(_duration, "  ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("\"timeInterval\": ");
    int _timeInterval = sim.getTimeInterval();
    _builder.append(_timeInterval, "  ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  private String escape(final String s) {
    if ((s == null)) {
      return "";
    }
    return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
  }
}
