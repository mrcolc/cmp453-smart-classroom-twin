/**
 */
package cmp453.group12.classroom;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see cmp453.group12.classroom.ClassroomFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface ClassroomPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "classroom";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.hacettepe.edu.tr/cmp453/group12/classroom";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "classroom";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ClassroomPackage eINSTANCE = cmp453.group12.classroom.impl.ClassroomPackageImpl.init();

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl <em>Smart Classroom System</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.SmartClassroomSystemImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSmartClassroomSystem()
	 * @generated
	 */
	int SMART_CLASSROOM_SYSTEM = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__NAME = 0;

	/**
	 * The feature id for the '<em><b>Classrooms</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__CLASSROOMS = 1;

	/**
	 * The feature id for the '<em><b>Courses</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__COURSES = 2;

	/**
	 * The feature id for the '<em><b>Simulation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__SIMULATION = 3;

	/**
	 * The feature id for the '<em><b>Notification Service</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE = 4;

	/**
	 * The feature id for the '<em><b>Automationrules</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES = 5;

	/**
	 * The number of structural features of the '<em>Smart Classroom System</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>Unique Rule Name</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM___UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Unique Course Code</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM___UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>DC01 Unique Classroom Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Smart Classroom System</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SMART_CLASSROOM_SYSTEM_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ClassroomImpl <em>Classroom</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ClassroomImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getClassroom()
	 * @generated
	 */
	int CLASSROOM = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__ID = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__NAME = 1;

	/**
	 * The feature id for the '<em><b>Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__CAPACITY = 2;

	/**
	 * The feature id for the '<em><b>Floor</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__FLOOR = 3;

	/**
	 * The feature id for the '<em><b>Schedules</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__SCHEDULES = 4;

	/**
	 * The feature id for the '<em><b>Equipments</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__EQUIPMENTS = 5;

	/**
	 * The feature id for the '<em><b>Sensors</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM__SENSORS = 6;

	/**
	 * The number of structural features of the '<em>Classroom</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM_FEATURE_COUNT = 7;

	/**
	 * The operation id for the '<em>DC04 Unique Sensor Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>DC03 Unique Equipment Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>DC10 Enrollment Capacity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC10_ENROLLMENT_CAPACITY__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>DC01 Classroom Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC01_CLASSROOM_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>DC02 Positive Capacity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>DC09 No Schedule Conflict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The number of operations of the '<em>Classroom</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASSROOM_OPERATION_COUNT = 6;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.EquipmentImpl <em>Equipment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.EquipmentImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getEquipment()
	 * @generated
	 */
	int EQUIPMENT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__ID = 0;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT__STATE = 1;

	/**
	 * The number of structural features of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>DC03 Equipment Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Equipment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUIPMENT_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ProjectorImpl <em>Projector</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ProjectorImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getProjector()
	 * @generated
	 */
	int PROJECTOR = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR__STATE = EQUIPMENT__STATE;

	/**
	 * The number of structural features of the '<em>Projector</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>DC03 Equipment Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP;

	/**
	 * The number of operations of the '<em>Projector</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROJECTOR_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.LightImpl <em>Light</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.LightImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getLight()
	 * @generated
	 */
	int LIGHT = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT__STATE = EQUIPMENT__STATE;

	/**
	 * The number of structural features of the '<em>Light</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>DC03 Equipment Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP;

	/**
	 * The number of operations of the '<em>Light</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIGHT_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.HVACImpl <em>HVAC</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.HVACImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getHVAC()
	 * @generated
	 */
	int HVAC = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__ID = EQUIPMENT__ID;

	/**
	 * The feature id for the '<em><b>State</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__STATE = EQUIPMENT__STATE;

	/**
	 * The feature id for the '<em><b>Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC__MODE = EQUIPMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_FEATURE_COUNT = EQUIPMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>DC03 Equipment Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP;

	/**
	 * The number of operations of the '<em>HVAC</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HVAC_OPERATION_COUNT = EQUIPMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.SensorImpl <em>Sensor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.SensorImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSensor()
	 * @generated
	 */
	int SENSOR = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__ID = 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__TYPE = 1;

	/**
	 * The feature id for the '<em><b>Measurement Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__MEASUREMENT_INTERVAL = 2;

	/**
	 * The number of structural features of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>DC04 Sensor Id Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR___DC04_SENSOR_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Positive Measurement Interval</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR___POSITIVE_MEASUREMENT_INTERVAL__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.CourseImpl <em>Course</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.CourseImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getCourse()
	 * @generated
	 */
	int COURSE = 7;

	/**
	 * The feature id for the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__CODE = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__NAME = 1;

	/**
	 * The feature id for the '<em><b>Registered Students</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE__REGISTERED_STUDENTS = 2;

	/**
	 * The number of structural features of the '<em>Course</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Non Negative Enrollment</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE___NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Course</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COURSE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ScheduleImpl <em>Schedule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ScheduleImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSchedule()
	 * @generated
	 */
	int SCHEDULE = 8;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE__DAY = 0;

	/**
	 * The feature id for the '<em><b>Start Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE__START_TIME = 1;

	/**
	 * The feature id for the '<em><b>End Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE__END_TIME = 2;

	/**
	 * The feature id for the '<em><b>Course</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE__COURSE = 3;

	/**
	 * The number of structural features of the '<em>Schedule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>DC08 Schedule Validity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE___DC08_SCHEDULE_VALIDITY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Schedule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCHEDULE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.AutomationRuleImpl <em>Automation Rule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.AutomationRuleImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAutomationRule()
	 * @generated
	 */
	int AUTOMATION_RULE = 9;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Conditions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__CONDITIONS = 1;

	/**
	 * The feature id for the '<em><b>Actions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__ACTIONS = 2;

	/**
	 * The feature id for the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE__CLASSROOM = 3;

	/**
	 * The number of structural features of the '<em>Automation Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>DC12 Rule Completeness</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE___DC12_RULE_COMPLETENESS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>DC13 Action Target In Classroom</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE___DC13_ACTION_TARGET_IN_CLASSROOM__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Automation Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMATION_RULE_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ConditionImpl <em>Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ConditionImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getCondition()
	 * @generated
	 */
	int CONDITION = 10;

	/**
	 * The number of structural features of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONDITION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ComparisonConditionImpl <em>Comparison Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ComparisonConditionImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getComparisonCondition()
	 * @generated
	 */
	int COMPARISON_CONDITION = 11;

	/**
	 * The feature id for the '<em><b>Variable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION__VARIABLE = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Operator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION__OPERATOR = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION__VALUE = CONDITION_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Comparison Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Valid Percentage Threshold</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION___VALID_PERCENTAGE_THRESHOLD__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Non Negative Occupancy Threshold</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION___NON_NEGATIVE_OCCUPANCY_THRESHOLD__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Non Negative Illuminance Threshold</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION___NON_NEGATIVE_ILLUMINANCE_THRESHOLD__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 2;

	/**
	 * The number of operations of the '<em>Comparison Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_CONDITION_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 3;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.AndConditionImpl <em>And Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.AndConditionImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAndCondition()
	 * @generated
	 */
	int AND_CONDITION = 12;

	/**
	 * The feature id for the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_CONDITION__LEFT = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Right</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_CONDITION__RIGHT = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>And Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_CONDITION_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>And Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_CONDITION_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.TemporalConditionImpl <em>Temporal Condition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.TemporalConditionImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getTemporalCondition()
	 * @generated
	 */
	int TEMPORAL_CONDITION = 13;

	/**
	 * The feature id for the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPORAL_CONDITION__DURATION_MINUTES = CONDITION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPORAL_CONDITION__CONDITION = CONDITION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Temporal Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPORAL_CONDITION_FEATURE_COUNT = CONDITION_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Positive Duration</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPORAL_CONDITION___POSITIVE_DURATION__DIAGNOSTICCHAIN_MAP = CONDITION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Temporal Condition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPORAL_CONDITION_OPERATION_COUNT = CONDITION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.ActionImpl <em>Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.ActionImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAction()
	 * @generated
	 */
	int ACTION = 14;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION__TYPE = 0;

	/**
	 * The feature id for the '<em><b>Target Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION__TARGET_MODE = 1;

	/**
	 * The feature id for the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION__MESSAGE = 2;

	/**
	 * The feature id for the '<em><b>Target Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION__TARGET_EQUIPMENT = 3;

	/**
	 * The feature id for the '<em><b>Target Notification Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION__TARGET_NOTIFICATION_SERVICE = 4;

	/**
	 * The number of structural features of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_FEATURE_COUNT = 5;

	/**
	 * The operation id for the '<em>DC13 Valid Action Target</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION___DC13_VALID_ACTION_TARGET__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>DC14 Valid HVAC Mode</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION___DC14_VALID_HVAC_MODE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Notify Has Message</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION___NOTIFY_HAS_MESSAGE__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.NotificationServiceImpl <em>Notification Service</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.NotificationServiceImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getNotificationService()
	 * @generated
	 */
	int NOTIFICATION_SERVICE = 15;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFICATION_SERVICE__NAME = 0;

	/**
	 * The number of structural features of the '<em>Notification Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFICATION_SERVICE_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Notification Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTIFICATION_SERVICE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.impl.SimulationImpl <em>Simulation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.impl.SimulationImpl
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSimulation()
	 * @generated
	 */
	int SIMULATION = 16;

	/**
	 * The feature id for the '<em><b>Start Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__START_TIME = 0;

	/**
	 * The feature id for the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__DURATION = 1;

	/**
	 * The feature id for the '<em><b>Time Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__TIME_INTERVAL = 2;

	/**
	 * The feature id for the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION__CLASSROOM = 3;

	/**
	 * The number of structural features of the '<em>Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Valid Start Time</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION___VALID_START_TIME__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>DC15 Positive Simulation Parameters</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION___DC15_POSITIVE_SIMULATION_PARAMETERS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIMULATION_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.OperationalState <em>Operational State</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.OperationalState
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getOperationalState()
	 * @generated
	 */
	int OPERATIONAL_STATE = 17;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.HVACMode <em>HVAC Mode</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.HVACMode
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getHVACMode()
	 * @generated
	 */
	int HVAC_MODE = 18;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.SensorType <em>Sensor Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.SensorType
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSensorType()
	 * @generated
	 */
	int SENSOR_TYPE = 19;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.DayOfWeek <em>Day Of Week</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.DayOfWeek
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getDayOfWeek()
	 * @generated
	 */
	int DAY_OF_WEEK = 20;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.ComparisonOperator <em>Comparison Operator</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.ComparisonOperator
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getComparisonOperator()
	 * @generated
	 */
	int COMPARISON_OPERATOR = 21;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.StateVariable <em>State Variable</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.StateVariable
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getStateVariable()
	 * @generated
	 */
	int STATE_VARIABLE = 22;

	/**
	 * The meta object id for the '{@link cmp453.group12.classroom.ActionType <em>Action Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group12.classroom.ActionType
	 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getActionType()
	 * @generated
	 */
	int ACTION_TYPE = 23;

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.SmartClassroomSystem <em>Smart Classroom System</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Smart Classroom System</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem
	 * @generated
	 */
	EClass getSmartClassroomSystem();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.SmartClassroomSystem#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getName()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EAttribute getSmartClassroomSystem_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.SmartClassroomSystem#getClassrooms <em>Classrooms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Classrooms</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getClassrooms()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EReference getSmartClassroomSystem_Classrooms();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.SmartClassroomSystem#getCourses <em>Courses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Courses</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getCourses()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EReference getSmartClassroomSystem_Courses();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group12.classroom.SmartClassroomSystem#getSimulation <em>Simulation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Simulation</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getSimulation()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EReference getSmartClassroomSystem_Simulation();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group12.classroom.SmartClassroomSystem#getNotificationService <em>Notification Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Notification Service</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getNotificationService()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EReference getSmartClassroomSystem_NotificationService();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.SmartClassroomSystem#getAutomationrules <em>Automationrules</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Automationrules</em>'.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#getAutomationrules()
	 * @see #getSmartClassroomSystem()
	 * @generated
	 */
	EReference getSmartClassroomSystem_Automationrules();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.SmartClassroomSystem#UniqueRuleName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Rule Name</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Rule Name</em>' operation.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#UniqueRuleName(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSmartClassroomSystem__UniqueRuleName__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.SmartClassroomSystem#UniqueCourseCode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Course Code</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Course Code</em>' operation.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#UniqueCourseCode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSmartClassroomSystem__UniqueCourseCode__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.SmartClassroomSystem#DC01_UniqueClassroomId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC01 Unique Classroom Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC01 Unique Classroom Id</em>' operation.
	 * @see cmp453.group12.classroom.SmartClassroomSystem#DC01_UniqueClassroomId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSmartClassroomSystem__DC01_UniqueClassroomId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Classroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Classroom</em>'.
	 * @see cmp453.group12.classroom.Classroom
	 * @generated
	 */
	EClass getClassroom();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Classroom#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group12.classroom.Classroom#getId()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Classroom#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group12.classroom.Classroom#getName()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Name();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Classroom#getCapacity <em>Capacity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacity</em>'.
	 * @see cmp453.group12.classroom.Classroom#getCapacity()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Capacity();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Classroom#getFloor <em>Floor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Floor</em>'.
	 * @see cmp453.group12.classroom.Classroom#getFloor()
	 * @see #getClassroom()
	 * @generated
	 */
	EAttribute getClassroom_Floor();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.Classroom#getSchedules <em>Schedules</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Schedules</em>'.
	 * @see cmp453.group12.classroom.Classroom#getSchedules()
	 * @see #getClassroom()
	 * @generated
	 */
	EReference getClassroom_Schedules();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.Classroom#getEquipments <em>Equipments</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Equipments</em>'.
	 * @see cmp453.group12.classroom.Classroom#getEquipments()
	 * @see #getClassroom()
	 * @generated
	 */
	EReference getClassroom_Equipments();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.Classroom#getSensors <em>Sensors</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sensors</em>'.
	 * @see cmp453.group12.classroom.Classroom#getSensors()
	 * @see #getClassroom()
	 * @generated
	 */
	EReference getClassroom_Sensors();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC04_UniqueSensorId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC04 Unique Sensor Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC04 Unique Sensor Id</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC04_UniqueSensorId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC03_UniqueEquipmentId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC03 Unique Equipment Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC03 Unique Equipment Id</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC03_UniqueEquipmentId(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC10_EnrollmentCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC10 Enrollment Capacity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC10 Enrollment Capacity</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC10_EnrollmentCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC10_EnrollmentCapacity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC01_ClassroomIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC01 Classroom Id Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC01 Classroom Id Not Empty</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC01_ClassroomIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC01_ClassroomIdNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC02_PositiveCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC02 Positive Capacity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC02 Positive Capacity</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC02_PositiveCapacity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Classroom#DC09_NoScheduleConflict(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC09 No Schedule Conflict</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC09 No Schedule Conflict</em>' operation.
	 * @see cmp453.group12.classroom.Classroom#DC09_NoScheduleConflict(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getClassroom__DC09_NoScheduleConflict__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Equipment <em>Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equipment</em>'.
	 * @see cmp453.group12.classroom.Equipment
	 * @generated
	 */
	EClass getEquipment();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Equipment#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group12.classroom.Equipment#getId()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Equipment#getState <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>State</em>'.
	 * @see cmp453.group12.classroom.Equipment#getState()
	 * @see #getEquipment()
	 * @generated
	 */
	EAttribute getEquipment_State();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Equipment#DC03_EquipmentIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC03 Equipment Id Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC03 Equipment Id Not Empty</em>' operation.
	 * @see cmp453.group12.classroom.Equipment#DC03_EquipmentIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getEquipment__DC03_EquipmentIdNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Projector <em>Projector</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Projector</em>'.
	 * @see cmp453.group12.classroom.Projector
	 * @generated
	 */
	EClass getProjector();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Light <em>Light</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Light</em>'.
	 * @see cmp453.group12.classroom.Light
	 * @generated
	 */
	EClass getLight();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.HVAC <em>HVAC</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>HVAC</em>'.
	 * @see cmp453.group12.classroom.HVAC
	 * @generated
	 */
	EClass getHVAC();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.HVAC#getMode <em>Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Mode</em>'.
	 * @see cmp453.group12.classroom.HVAC#getMode()
	 * @see #getHVAC()
	 * @generated
	 */
	EAttribute getHVAC_Mode();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Sensor <em>Sensor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sensor</em>'.
	 * @see cmp453.group12.classroom.Sensor
	 * @generated
	 */
	EClass getSensor();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Sensor#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see cmp453.group12.classroom.Sensor#getId()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_Id();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Sensor#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see cmp453.group12.classroom.Sensor#getType()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_Type();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Sensor#getMeasurementInterval <em>Measurement Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Measurement Interval</em>'.
	 * @see cmp453.group12.classroom.Sensor#getMeasurementInterval()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_MeasurementInterval();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Sensor#DC04_SensorIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC04 Sensor Id Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC04 Sensor Id Not Empty</em>' operation.
	 * @see cmp453.group12.classroom.Sensor#DC04_SensorIdNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSensor__DC04_SensorIdNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Sensor#PositiveMeasurementInterval(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Measurement Interval</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Measurement Interval</em>' operation.
	 * @see cmp453.group12.classroom.Sensor#PositiveMeasurementInterval(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSensor__PositiveMeasurementInterval__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Course <em>Course</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Course</em>'.
	 * @see cmp453.group12.classroom.Course
	 * @generated
	 */
	EClass getCourse();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Course#getCode <em>Code</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Code</em>'.
	 * @see cmp453.group12.classroom.Course#getCode()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_Code();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Course#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group12.classroom.Course#getName()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_Name();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Course#getRegisteredStudents <em>Registered Students</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Registered Students</em>'.
	 * @see cmp453.group12.classroom.Course#getRegisteredStudents()
	 * @see #getCourse()
	 * @generated
	 */
	EAttribute getCourse_RegisteredStudents();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Course#NonNegativeEnrollment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Negative Enrollment</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Negative Enrollment</em>' operation.
	 * @see cmp453.group12.classroom.Course#NonNegativeEnrollment(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCourse__NonNegativeEnrollment__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Schedule <em>Schedule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Schedule</em>'.
	 * @see cmp453.group12.classroom.Schedule
	 * @generated
	 */
	EClass getSchedule();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Schedule#getDay <em>Day</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Day</em>'.
	 * @see cmp453.group12.classroom.Schedule#getDay()
	 * @see #getSchedule()
	 * @generated
	 */
	EAttribute getSchedule_Day();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Schedule#getStartTime <em>Start Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Start Time</em>'.
	 * @see cmp453.group12.classroom.Schedule#getStartTime()
	 * @see #getSchedule()
	 * @generated
	 */
	EAttribute getSchedule_StartTime();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Schedule#getEndTime <em>End Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>End Time</em>'.
	 * @see cmp453.group12.classroom.Schedule#getEndTime()
	 * @see #getSchedule()
	 * @generated
	 */
	EAttribute getSchedule_EndTime();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group12.classroom.Schedule#getCourse <em>Course</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Course</em>'.
	 * @see cmp453.group12.classroom.Schedule#getCourse()
	 * @see #getSchedule()
	 * @generated
	 */
	EReference getSchedule_Course();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Schedule#DC08_ScheduleValidity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC08 Schedule Validity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC08 Schedule Validity</em>' operation.
	 * @see cmp453.group12.classroom.Schedule#DC08_ScheduleValidity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSchedule__DC08_ScheduleValidity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.AutomationRule <em>Automation Rule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Automation Rule</em>'.
	 * @see cmp453.group12.classroom.AutomationRule
	 * @generated
	 */
	EClass getAutomationRule();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.AutomationRule#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group12.classroom.AutomationRule#getName()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EAttribute getAutomationRule_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.AutomationRule#getConditions <em>Conditions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Conditions</em>'.
	 * @see cmp453.group12.classroom.AutomationRule#getConditions()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Conditions();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group12.classroom.AutomationRule#getActions <em>Actions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actions</em>'.
	 * @see cmp453.group12.classroom.AutomationRule#getActions()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Actions();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group12.classroom.AutomationRule#getClassroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Classroom</em>'.
	 * @see cmp453.group12.classroom.AutomationRule#getClassroom()
	 * @see #getAutomationRule()
	 * @generated
	 */
	EReference getAutomationRule_Classroom();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.AutomationRule#DC12_RuleCompleteness(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC12 Rule Completeness</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC12 Rule Completeness</em>' operation.
	 * @see cmp453.group12.classroom.AutomationRule#DC12_RuleCompleteness(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAutomationRule__DC12_RuleCompleteness__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.AutomationRule#DC13_ActionTargetInClassroom(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC13 Action Target In Classroom</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC13 Action Target In Classroom</em>' operation.
	 * @see cmp453.group12.classroom.AutomationRule#DC13_ActionTargetInClassroom(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAutomationRule__DC13_ActionTargetInClassroom__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Condition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Condition</em>'.
	 * @see cmp453.group12.classroom.Condition
	 * @generated
	 */
	EClass getCondition();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.ComparisonCondition <em>Comparison Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Comparison Condition</em>'.
	 * @see cmp453.group12.classroom.ComparisonCondition
	 * @generated
	 */
	EClass getComparisonCondition();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.ComparisonCondition#getVariable <em>Variable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Variable</em>'.
	 * @see cmp453.group12.classroom.ComparisonCondition#getVariable()
	 * @see #getComparisonCondition()
	 * @generated
	 */
	EAttribute getComparisonCondition_Variable();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.ComparisonCondition#getOperator <em>Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operator</em>'.
	 * @see cmp453.group12.classroom.ComparisonCondition#getOperator()
	 * @see #getComparisonCondition()
	 * @generated
	 */
	EAttribute getComparisonCondition_Operator();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.ComparisonCondition#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see cmp453.group12.classroom.ComparisonCondition#getValue()
	 * @see #getComparisonCondition()
	 * @generated
	 */
	EAttribute getComparisonCondition_Value();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.ComparisonCondition#ValidPercentageThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Percentage Threshold</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Percentage Threshold</em>' operation.
	 * @see cmp453.group12.classroom.ComparisonCondition#ValidPercentageThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparisonCondition__ValidPercentageThreshold__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.ComparisonCondition#NonNegativeOccupancyThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Negative Occupancy Threshold</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Negative Occupancy Threshold</em>' operation.
	 * @see cmp453.group12.classroom.ComparisonCondition#NonNegativeOccupancyThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparisonCondition__NonNegativeOccupancyThreshold__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.ComparisonCondition#NonNegativeIlluminanceThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Negative Illuminance Threshold</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Negative Illuminance Threshold</em>' operation.
	 * @see cmp453.group12.classroom.ComparisonCondition#NonNegativeIlluminanceThreshold(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getComparisonCondition__NonNegativeIlluminanceThreshold__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.AndCondition <em>And Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>And Condition</em>'.
	 * @see cmp453.group12.classroom.AndCondition
	 * @generated
	 */
	EClass getAndCondition();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group12.classroom.AndCondition#getLeft <em>Left</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Left</em>'.
	 * @see cmp453.group12.classroom.AndCondition#getLeft()
	 * @see #getAndCondition()
	 * @generated
	 */
	EReference getAndCondition_Left();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group12.classroom.AndCondition#getRight <em>Right</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Right</em>'.
	 * @see cmp453.group12.classroom.AndCondition#getRight()
	 * @see #getAndCondition()
	 * @generated
	 */
	EReference getAndCondition_Right();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.TemporalCondition <em>Temporal Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Temporal Condition</em>'.
	 * @see cmp453.group12.classroom.TemporalCondition
	 * @generated
	 */
	EClass getTemporalCondition();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.TemporalCondition#getDurationMinutes <em>Duration Minutes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Duration Minutes</em>'.
	 * @see cmp453.group12.classroom.TemporalCondition#getDurationMinutes()
	 * @see #getTemporalCondition()
	 * @generated
	 */
	EAttribute getTemporalCondition_DurationMinutes();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group12.classroom.TemporalCondition#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Condition</em>'.
	 * @see cmp453.group12.classroom.TemporalCondition#getCondition()
	 * @see #getTemporalCondition()
	 * @generated
	 */
	EReference getTemporalCondition_Condition();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.TemporalCondition#PositiveDuration(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Duration</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Duration</em>' operation.
	 * @see cmp453.group12.classroom.TemporalCondition#PositiveDuration(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTemporalCondition__PositiveDuration__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Action <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action</em>'.
	 * @see cmp453.group12.classroom.Action
	 * @generated
	 */
	EClass getAction();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Action#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see cmp453.group12.classroom.Action#getType()
	 * @see #getAction()
	 * @generated
	 */
	EAttribute getAction_Type();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Action#getTargetMode <em>Target Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Mode</em>'.
	 * @see cmp453.group12.classroom.Action#getTargetMode()
	 * @see #getAction()
	 * @generated
	 */
	EAttribute getAction_TargetMode();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Action#getMessage <em>Message</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Message</em>'.
	 * @see cmp453.group12.classroom.Action#getMessage()
	 * @see #getAction()
	 * @generated
	 */
	EAttribute getAction_Message();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group12.classroom.Action#getTargetEquipment <em>Target Equipment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target Equipment</em>'.
	 * @see cmp453.group12.classroom.Action#getTargetEquipment()
	 * @see #getAction()
	 * @generated
	 */
	EReference getAction_TargetEquipment();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group12.classroom.Action#getTargetNotificationService <em>Target Notification Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target Notification Service</em>'.
	 * @see cmp453.group12.classroom.Action#getTargetNotificationService()
	 * @see #getAction()
	 * @generated
	 */
	EReference getAction_TargetNotificationService();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Action#DC13_ValidActionTarget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC13 Valid Action Target</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC13 Valid Action Target</em>' operation.
	 * @see cmp453.group12.classroom.Action#DC13_ValidActionTarget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAction__DC13_ValidActionTarget__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Action#DC14_ValidHVACMode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC14 Valid HVAC Mode</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC14 Valid HVAC Mode</em>' operation.
	 * @see cmp453.group12.classroom.Action#DC14_ValidHVACMode(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAction__DC14_ValidHVACMode__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Action#NotifyHasMessage(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Notify Has Message</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Notify Has Message</em>' operation.
	 * @see cmp453.group12.classroom.Action#NotifyHasMessage(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getAction__NotifyHasMessage__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.NotificationService <em>Notification Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Notification Service</em>'.
	 * @see cmp453.group12.classroom.NotificationService
	 * @generated
	 */
	EClass getNotificationService();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.NotificationService#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group12.classroom.NotificationService#getName()
	 * @see #getNotificationService()
	 * @generated
	 */
	EAttribute getNotificationService_Name();

	/**
	 * Returns the meta object for class '{@link cmp453.group12.classroom.Simulation <em>Simulation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Simulation</em>'.
	 * @see cmp453.group12.classroom.Simulation
	 * @generated
	 */
	EClass getSimulation();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Simulation#getStartTime <em>Start Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Start Time</em>'.
	 * @see cmp453.group12.classroom.Simulation#getStartTime()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_StartTime();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Simulation#getDuration <em>Duration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Duration</em>'.
	 * @see cmp453.group12.classroom.Simulation#getDuration()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_Duration();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group12.classroom.Simulation#getTimeInterval <em>Time Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Time Interval</em>'.
	 * @see cmp453.group12.classroom.Simulation#getTimeInterval()
	 * @see #getSimulation()
	 * @generated
	 */
	EAttribute getSimulation_TimeInterval();

	/**
	 * Returns the meta object for the reference '{@link cmp453.group12.classroom.Simulation#getClassroom <em>Classroom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Classroom</em>'.
	 * @see cmp453.group12.classroom.Simulation#getClassroom()
	 * @see #getSimulation()
	 * @generated
	 */
	EReference getSimulation_Classroom();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Simulation#ValidStartTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Start Time</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Start Time</em>' operation.
	 * @see cmp453.group12.classroom.Simulation#ValidStartTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSimulation__ValidStartTime__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link cmp453.group12.classroom.Simulation#DC15_PositiveSimulationParameters(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>DC15 Positive Simulation Parameters</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>DC15 Positive Simulation Parameters</em>' operation.
	 * @see cmp453.group12.classroom.Simulation#DC15_PositiveSimulationParameters(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSimulation__DC15_PositiveSimulationParameters__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.OperationalState <em>Operational State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Operational State</em>'.
	 * @see cmp453.group12.classroom.OperationalState
	 * @generated
	 */
	EEnum getOperationalState();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.HVACMode <em>HVAC Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>HVAC Mode</em>'.
	 * @see cmp453.group12.classroom.HVACMode
	 * @generated
	 */
	EEnum getHVACMode();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.SensorType <em>Sensor Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Sensor Type</em>'.
	 * @see cmp453.group12.classroom.SensorType
	 * @generated
	 */
	EEnum getSensorType();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.DayOfWeek <em>Day Of Week</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Day Of Week</em>'.
	 * @see cmp453.group12.classroom.DayOfWeek
	 * @generated
	 */
	EEnum getDayOfWeek();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.ComparisonOperator <em>Comparison Operator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Comparison Operator</em>'.
	 * @see cmp453.group12.classroom.ComparisonOperator
	 * @generated
	 */
	EEnum getComparisonOperator();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.StateVariable <em>State Variable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>State Variable</em>'.
	 * @see cmp453.group12.classroom.StateVariable
	 * @generated
	 */
	EEnum getStateVariable();

	/**
	 * Returns the meta object for enum '{@link cmp453.group12.classroom.ActionType <em>Action Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Action Type</em>'.
	 * @see cmp453.group12.classroom.ActionType
	 * @generated
	 */
	EEnum getActionType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ClassroomFactory getClassroomFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl <em>Smart Classroom System</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.SmartClassroomSystemImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSmartClassroomSystem()
		 * @generated
		 */
		EClass SMART_CLASSROOM_SYSTEM = eINSTANCE.getSmartClassroomSystem();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SMART_CLASSROOM_SYSTEM__NAME = eINSTANCE.getSmartClassroomSystem_Name();

		/**
		 * The meta object literal for the '<em><b>Classrooms</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SMART_CLASSROOM_SYSTEM__CLASSROOMS = eINSTANCE.getSmartClassroomSystem_Classrooms();

		/**
		 * The meta object literal for the '<em><b>Courses</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SMART_CLASSROOM_SYSTEM__COURSES = eINSTANCE.getSmartClassroomSystem_Courses();

		/**
		 * The meta object literal for the '<em><b>Simulation</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SMART_CLASSROOM_SYSTEM__SIMULATION = eINSTANCE.getSmartClassroomSystem_Simulation();

		/**
		 * The meta object literal for the '<em><b>Notification Service</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE = eINSTANCE
				.getSmartClassroomSystem_NotificationService();

		/**
		 * The meta object literal for the '<em><b>Automationrules</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES = eINSTANCE.getSmartClassroomSystem_Automationrules();

		/**
		 * The meta object literal for the '<em><b>Unique Rule Name</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SMART_CLASSROOM_SYSTEM___UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSmartClassroomSystem__UniqueRuleName__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Course Code</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SMART_CLASSROOM_SYSTEM___UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSmartClassroomSystem__UniqueCourseCode__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC01 Unique Classroom Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SMART_CLASSROOM_SYSTEM___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSmartClassroomSystem__DC01_UniqueClassroomId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ClassroomImpl <em>Classroom</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ClassroomImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getClassroom()
		 * @generated
		 */
		EClass CLASSROOM = eINSTANCE.getClassroom();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__ID = eINSTANCE.getClassroom_Id();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__NAME = eINSTANCE.getClassroom_Name();

		/**
		 * The meta object literal for the '<em><b>Capacity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__CAPACITY = eINSTANCE.getClassroom_Capacity();

		/**
		 * The meta object literal for the '<em><b>Floor</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CLASSROOM__FLOOR = eINSTANCE.getClassroom_Floor();

		/**
		 * The meta object literal for the '<em><b>Schedules</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CLASSROOM__SCHEDULES = eINSTANCE.getClassroom_Schedules();

		/**
		 * The meta object literal for the '<em><b>Equipments</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CLASSROOM__EQUIPMENTS = eINSTANCE.getClassroom_Equipments();

		/**
		 * The meta object literal for the '<em><b>Sensors</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CLASSROOM__SENSORS = eINSTANCE.getClassroom_Sensors();

		/**
		 * The meta object literal for the '<em><b>DC04 Unique Sensor Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC03 Unique Equipment Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC10 Enrollment Capacity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC10_ENROLLMENT_CAPACITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC10_EnrollmentCapacity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC01 Classroom Id Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC01_CLASSROOM_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC01_ClassroomIdNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC02 Positive Capacity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC09 No Schedule Conflict</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CLASSROOM___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getClassroom__DC09_NoScheduleConflict__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.EquipmentImpl <em>Equipment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.EquipmentImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getEquipment()
		 * @generated
		 */
		EClass EQUIPMENT = eINSTANCE.getEquipment();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__ID = eINSTANCE.getEquipment_Id();

		/**
		 * The meta object literal for the '<em><b>State</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EQUIPMENT__STATE = eINSTANCE.getEquipment_State();

		/**
		 * The meta object literal for the '<em><b>DC03 Equipment Id Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getEquipment__DC03_EquipmentIdNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ProjectorImpl <em>Projector</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ProjectorImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getProjector()
		 * @generated
		 */
		EClass PROJECTOR = eINSTANCE.getProjector();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.LightImpl <em>Light</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.LightImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getLight()
		 * @generated
		 */
		EClass LIGHT = eINSTANCE.getLight();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.HVACImpl <em>HVAC</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.HVACImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getHVAC()
		 * @generated
		 */
		EClass HVAC = eINSTANCE.getHVAC();

		/**
		 * The meta object literal for the '<em><b>Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HVAC__MODE = eINSTANCE.getHVAC_Mode();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.SensorImpl <em>Sensor</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.SensorImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSensor()
		 * @generated
		 */
		EClass SENSOR = eINSTANCE.getSensor();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__ID = eINSTANCE.getSensor_Id();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__TYPE = eINSTANCE.getSensor_Type();

		/**
		 * The meta object literal for the '<em><b>Measurement Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__MEASUREMENT_INTERVAL = eINSTANCE.getSensor_MeasurementInterval();

		/**
		 * The meta object literal for the '<em><b>DC04 Sensor Id Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SENSOR___DC04_SENSOR_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSensor__DC04_SensorIdNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Positive Measurement Interval</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SENSOR___POSITIVE_MEASUREMENT_INTERVAL__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSensor__PositiveMeasurementInterval__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.CourseImpl <em>Course</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.CourseImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getCourse()
		 * @generated
		 */
		EClass COURSE = eINSTANCE.getCourse();

		/**
		 * The meta object literal for the '<em><b>Code</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__CODE = eINSTANCE.getCourse_Code();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__NAME = eINSTANCE.getCourse_Name();

		/**
		 * The meta object literal for the '<em><b>Registered Students</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COURSE__REGISTERED_STUDENTS = eINSTANCE.getCourse_RegisteredStudents();

		/**
		 * The meta object literal for the '<em><b>Non Negative Enrollment</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COURSE___NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getCourse__NonNegativeEnrollment__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ScheduleImpl <em>Schedule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ScheduleImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSchedule()
		 * @generated
		 */
		EClass SCHEDULE = eINSTANCE.getSchedule();

		/**
		 * The meta object literal for the '<em><b>Day</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE__DAY = eINSTANCE.getSchedule_Day();

		/**
		 * The meta object literal for the '<em><b>Start Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE__START_TIME = eINSTANCE.getSchedule_StartTime();

		/**
		 * The meta object literal for the '<em><b>End Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCHEDULE__END_TIME = eINSTANCE.getSchedule_EndTime();

		/**
		 * The meta object literal for the '<em><b>Course</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCHEDULE__COURSE = eINSTANCE.getSchedule_Course();

		/**
		 * The meta object literal for the '<em><b>DC08 Schedule Validity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SCHEDULE___DC08_SCHEDULE_VALIDITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSchedule__DC08_ScheduleValidity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.AutomationRuleImpl <em>Automation Rule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.AutomationRuleImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAutomationRule()
		 * @generated
		 */
		EClass AUTOMATION_RULE = eINSTANCE.getAutomationRule();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOMATION_RULE__NAME = eINSTANCE.getAutomationRule_Name();

		/**
		 * The meta object literal for the '<em><b>Conditions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__CONDITIONS = eINSTANCE.getAutomationRule_Conditions();

		/**
		 * The meta object literal for the '<em><b>Actions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__ACTIONS = eINSTANCE.getAutomationRule_Actions();

		/**
		 * The meta object literal for the '<em><b>Classroom</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AUTOMATION_RULE__CLASSROOM = eINSTANCE.getAutomationRule_Classroom();

		/**
		 * The meta object literal for the '<em><b>DC12 Rule Completeness</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation AUTOMATION_RULE___DC12_RULE_COMPLETENESS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAutomationRule__DC12_RuleCompleteness__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC13 Action Target In Classroom</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation AUTOMATION_RULE___DC13_ACTION_TARGET_IN_CLASSROOM__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAutomationRule__DC13_ActionTargetInClassroom__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ConditionImpl <em>Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ConditionImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getCondition()
		 * @generated
		 */
		EClass CONDITION = eINSTANCE.getCondition();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ComparisonConditionImpl <em>Comparison Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ComparisonConditionImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getComparisonCondition()
		 * @generated
		 */
		EClass COMPARISON_CONDITION = eINSTANCE.getComparisonCondition();

		/**
		 * The meta object literal for the '<em><b>Variable</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON_CONDITION__VARIABLE = eINSTANCE.getComparisonCondition_Variable();

		/**
		 * The meta object literal for the '<em><b>Operator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON_CONDITION__OPERATOR = eINSTANCE.getComparisonCondition_Operator();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPARISON_CONDITION__VALUE = eINSTANCE.getComparisonCondition_Value();

		/**
		 * The meta object literal for the '<em><b>Valid Percentage Threshold</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON_CONDITION___VALID_PERCENTAGE_THRESHOLD__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getComparisonCondition__ValidPercentageThreshold__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Non Negative Occupancy Threshold</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON_CONDITION___NON_NEGATIVE_OCCUPANCY_THRESHOLD__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getComparisonCondition__NonNegativeOccupancyThreshold__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Non Negative Illuminance Threshold</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPARISON_CONDITION___NON_NEGATIVE_ILLUMINANCE_THRESHOLD__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getComparisonCondition__NonNegativeIlluminanceThreshold__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.AndConditionImpl <em>And Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.AndConditionImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAndCondition()
		 * @generated
		 */
		EClass AND_CONDITION = eINSTANCE.getAndCondition();

		/**
		 * The meta object literal for the '<em><b>Left</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AND_CONDITION__LEFT = eINSTANCE.getAndCondition_Left();

		/**
		 * The meta object literal for the '<em><b>Right</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AND_CONDITION__RIGHT = eINSTANCE.getAndCondition_Right();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.TemporalConditionImpl <em>Temporal Condition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.TemporalConditionImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getTemporalCondition()
		 * @generated
		 */
		EClass TEMPORAL_CONDITION = eINSTANCE.getTemporalCondition();

		/**
		 * The meta object literal for the '<em><b>Duration Minutes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEMPORAL_CONDITION__DURATION_MINUTES = eINSTANCE.getTemporalCondition_DurationMinutes();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEMPORAL_CONDITION__CONDITION = eINSTANCE.getTemporalCondition_Condition();

		/**
		 * The meta object literal for the '<em><b>Positive Duration</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEMPORAL_CONDITION___POSITIVE_DURATION__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getTemporalCondition__PositiveDuration__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.ActionImpl <em>Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.ActionImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getAction()
		 * @generated
		 */
		EClass ACTION = eINSTANCE.getAction();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTION__TYPE = eINSTANCE.getAction_Type();

		/**
		 * The meta object literal for the '<em><b>Target Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTION__TARGET_MODE = eINSTANCE.getAction_TargetMode();

		/**
		 * The meta object literal for the '<em><b>Message</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTION__MESSAGE = eINSTANCE.getAction_Message();

		/**
		 * The meta object literal for the '<em><b>Target Equipment</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACTION__TARGET_EQUIPMENT = eINSTANCE.getAction_TargetEquipment();

		/**
		 * The meta object literal for the '<em><b>Target Notification Service</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACTION__TARGET_NOTIFICATION_SERVICE = eINSTANCE.getAction_TargetNotificationService();

		/**
		 * The meta object literal for the '<em><b>DC13 Valid Action Target</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACTION___DC13_VALID_ACTION_TARGET__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAction__DC13_ValidActionTarget__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC14 Valid HVAC Mode</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACTION___DC14_VALID_HVAC_MODE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAction__DC14_ValidHVACMode__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Notify Has Message</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACTION___NOTIFY_HAS_MESSAGE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getAction__NotifyHasMessage__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.NotificationServiceImpl <em>Notification Service</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.NotificationServiceImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getNotificationService()
		 * @generated
		 */
		EClass NOTIFICATION_SERVICE = eINSTANCE.getNotificationService();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NOTIFICATION_SERVICE__NAME = eINSTANCE.getNotificationService_Name();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.impl.SimulationImpl <em>Simulation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.impl.SimulationImpl
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSimulation()
		 * @generated
		 */
		EClass SIMULATION = eINSTANCE.getSimulation();

		/**
		 * The meta object literal for the '<em><b>Start Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__START_TIME = eINSTANCE.getSimulation_StartTime();

		/**
		 * The meta object literal for the '<em><b>Duration</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__DURATION = eINSTANCE.getSimulation_Duration();

		/**
		 * The meta object literal for the '<em><b>Time Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIMULATION__TIME_INTERVAL = eINSTANCE.getSimulation_TimeInterval();

		/**
		 * The meta object literal for the '<em><b>Classroom</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIMULATION__CLASSROOM = eINSTANCE.getSimulation_Classroom();

		/**
		 * The meta object literal for the '<em><b>Valid Start Time</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIMULATION___VALID_START_TIME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSimulation__ValidStartTime__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>DC15 Positive Simulation Parameters</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SIMULATION___DC15_POSITIVE_SIMULATION_PARAMETERS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getSimulation__DC15_PositiveSimulationParameters__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.OperationalState <em>Operational State</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.OperationalState
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getOperationalState()
		 * @generated
		 */
		EEnum OPERATIONAL_STATE = eINSTANCE.getOperationalState();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.HVACMode <em>HVAC Mode</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.HVACMode
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getHVACMode()
		 * @generated
		 */
		EEnum HVAC_MODE = eINSTANCE.getHVACMode();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.SensorType <em>Sensor Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.SensorType
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getSensorType()
		 * @generated
		 */
		EEnum SENSOR_TYPE = eINSTANCE.getSensorType();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.DayOfWeek <em>Day Of Week</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.DayOfWeek
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getDayOfWeek()
		 * @generated
		 */
		EEnum DAY_OF_WEEK = eINSTANCE.getDayOfWeek();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.ComparisonOperator <em>Comparison Operator</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.ComparisonOperator
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getComparisonOperator()
		 * @generated
		 */
		EEnum COMPARISON_OPERATOR = eINSTANCE.getComparisonOperator();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.StateVariable <em>State Variable</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.StateVariable
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getStateVariable()
		 * @generated
		 */
		EEnum STATE_VARIABLE = eINSTANCE.getStateVariable();

		/**
		 * The meta object literal for the '{@link cmp453.group12.classroom.ActionType <em>Action Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group12.classroom.ActionType
		 * @see cmp453.group12.classroom.impl.ClassroomPackageImpl#getActionType()
		 * @generated
		 */
		EEnum ACTION_TYPE = eINSTANCE.getActionType();

	}

} //ClassroomPackage
