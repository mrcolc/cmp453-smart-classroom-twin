/**
 */
package cmp453.group12.classroom.util;

import cmp453.group12.classroom.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see cmp453.group12.classroom.ClassroomPackage
 * @generated
 */
public class ClassroomValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ClassroomValidator INSTANCE = new ClassroomValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "cmp453.group12.classroom";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Rule Name' of 'Smart Classroom System'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SMART_CLASSROOM_SYSTEM__UNIQUE_RULE_NAME = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Course Code' of 'Smart Classroom System'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SMART_CLASSROOM_SYSTEM__UNIQUE_COURSE_CODE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC01 Unique Classroom Id' of 'Smart Classroom System'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SMART_CLASSROOM_SYSTEM__DC01_UNIQUE_CLASSROOM_ID = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC04 Unique Sensor Id' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC04_UNIQUE_SENSOR_ID = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC03 Unique Equipment Id' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC03_UNIQUE_EQUIPMENT_ID = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC10 Enrollment Capacity' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC10_ENROLLMENT_CAPACITY = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC01 Classroom Id Not Empty' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC01_CLASSROOM_ID_NOT_EMPTY = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC02 Positive Capacity' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC02_POSITIVE_CAPACITY = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC09 No Schedule Conflict' of 'Classroom'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CLASSROOM__DC09_NO_SCHEDULE_CONFLICT = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC03 Equipment Id Not Empty' of 'Equipment'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EQUIPMENT__DC03_EQUIPMENT_ID_NOT_EMPTY = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC04 Sensor Id Not Empty' of 'Sensor'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SENSOR__DC04_SENSOR_ID_NOT_EMPTY = 11;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Measurement Interval' of 'Sensor'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SENSOR__POSITIVE_MEASUREMENT_INTERVAL = 12;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Enrollment' of 'Course'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COURSE__NON_NEGATIVE_ENROLLMENT = 13;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC08 Schedule Validity' of 'Schedule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SCHEDULE__DC08_SCHEDULE_VALIDITY = 14;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC12 Rule Completeness' of 'Automation Rule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATION_RULE__DC12_RULE_COMPLETENESS = 15;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC13 Action Target In Classroom' of 'Automation Rule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATION_RULE__DC13_ACTION_TARGET_IN_CLASSROOM = 16;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Percentage Threshold' of 'Comparison Condition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON_CONDITION__VALID_PERCENTAGE_THRESHOLD = 17;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Occupancy Threshold' of 'Comparison Condition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON_CONDITION__NON_NEGATIVE_OCCUPANCY_THRESHOLD = 18;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Illuminance Threshold' of 'Comparison Condition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPARISON_CONDITION__NON_NEGATIVE_ILLUMINANCE_THRESHOLD = 19;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Duration' of 'Temporal Condition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TEMPORAL_CONDITION__POSITIVE_DURATION = 20;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC13 Valid Action Target' of 'Action'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ACTION__DC13_VALID_ACTION_TARGET = 21;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC14 Valid HVAC Mode' of 'Action'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ACTION__DC14_VALID_HVAC_MODE = 22;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Notify Has Message' of 'Action'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ACTION__NOTIFY_HAS_MESSAGE = 23;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Start Time' of 'Simulation'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIMULATION__VALID_START_TIME = 24;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'DC15 Positive Simulation Parameters' of 'Simulation'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SIMULATION__DC15_POSITIVE_SIMULATION_PARAMETERS = 25;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 25;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ClassroomValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return ClassroomPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM:
			return validateSmartClassroomSystem((SmartClassroomSystem) value, diagnostics, context);
		case ClassroomPackage.CLASSROOM:
			return validateClassroom((Classroom) value, diagnostics, context);
		case ClassroomPackage.EQUIPMENT:
			return validateEquipment((Equipment) value, diagnostics, context);
		case ClassroomPackage.PROJECTOR:
			return validateProjector((Projector) value, diagnostics, context);
		case ClassroomPackage.LIGHT:
			return validateLight((Light) value, diagnostics, context);
		case ClassroomPackage.HVAC:
			return validateHVAC((HVAC) value, diagnostics, context);
		case ClassroomPackage.SENSOR:
			return validateSensor((Sensor) value, diagnostics, context);
		case ClassroomPackage.COURSE:
			return validateCourse((Course) value, diagnostics, context);
		case ClassroomPackage.SCHEDULE:
			return validateSchedule((Schedule) value, diagnostics, context);
		case ClassroomPackage.AUTOMATION_RULE:
			return validateAutomationRule((AutomationRule) value, diagnostics, context);
		case ClassroomPackage.CONDITION:
			return validateCondition((Condition) value, diagnostics, context);
		case ClassroomPackage.COMPARISON_CONDITION:
			return validateComparisonCondition((ComparisonCondition) value, diagnostics, context);
		case ClassroomPackage.AND_CONDITION:
			return validateAndCondition((AndCondition) value, diagnostics, context);
		case ClassroomPackage.TEMPORAL_CONDITION:
			return validateTemporalCondition((TemporalCondition) value, diagnostics, context);
		case ClassroomPackage.ACTION:
			return validateAction((Action) value, diagnostics, context);
		case ClassroomPackage.NOTIFICATION_SERVICE:
			return validateNotificationService((NotificationService) value, diagnostics, context);
		case ClassroomPackage.SIMULATION:
			return validateSimulation((Simulation) value, diagnostics, context);
		case ClassroomPackage.OPERATIONAL_STATE:
			return validateOperationalState((OperationalState) value, diagnostics, context);
		case ClassroomPackage.HVAC_MODE:
			return validateHVACMode((HVACMode) value, diagnostics, context);
		case ClassroomPackage.SENSOR_TYPE:
			return validateSensorType((SensorType) value, diagnostics, context);
		case ClassroomPackage.DAY_OF_WEEK:
			return validateDayOfWeek((DayOfWeek) value, diagnostics, context);
		case ClassroomPackage.COMPARISON_OPERATOR:
			return validateComparisonOperator((ComparisonOperator) value, diagnostics, context);
		case ClassroomPackage.STATE_VARIABLE:
			return validateStateVariable((StateVariable) value, diagnostics, context);
		case ClassroomPackage.ACTION_TYPE:
			return validateActionType((ActionType) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSmartClassroomSystem(SmartClassroomSystem smartClassroomSystem, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(smartClassroomSystem, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSmartClassroomSystem_DC01_UniqueClassroomId(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSmartClassroomSystem_UniqueRuleName(smartClassroomSystem, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSmartClassroomSystem_UniqueCourseCode(smartClassroomSystem, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC01_UniqueClassroomId constraint of '<em>Smart Classroom System</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSmartClassroomSystem_DC01_UniqueClassroomId(SmartClassroomSystem smartClassroomSystem,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return smartClassroomSystem.DC01_UniqueClassroomId(diagnostics, context);
	}

	/**
	 * Validates the UniqueRuleName constraint of '<em>Smart Classroom System</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSmartClassroomSystem_UniqueRuleName(SmartClassroomSystem smartClassroomSystem,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return smartClassroomSystem.UniqueRuleName(diagnostics, context);
	}

	/**
	 * Validates the UniqueCourseCode constraint of '<em>Smart Classroom System</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSmartClassroomSystem_UniqueCourseCode(SmartClassroomSystem smartClassroomSystem,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return smartClassroomSystem.UniqueCourseCode(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom(Classroom classroom, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(classroom, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC09_NoScheduleConflict(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC04_UniqueSensorId(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC03_UniqueEquipmentId(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC10_EnrollmentCapacity(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC01_ClassroomIdNotEmpty(classroom, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateClassroom_DC02_PositiveCapacity(classroom, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC09_NoScheduleConflict constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC09_NoScheduleConflict(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC09_NoScheduleConflict(diagnostics, context);
	}

	/**
	 * Validates the DC04_UniqueSensorId constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC04_UniqueSensorId(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC04_UniqueSensorId(diagnostics, context);
	}

	/**
	 * Validates the DC03_UniqueEquipmentId constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC03_UniqueEquipmentId(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC03_UniqueEquipmentId(diagnostics, context);
	}

	/**
	 * Validates the DC10_EnrollmentCapacity constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC10_EnrollmentCapacity(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC10_EnrollmentCapacity(diagnostics, context);
	}

	/**
	 * Validates the DC01_ClassroomIdNotEmpty constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC01_ClassroomIdNotEmpty(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC01_ClassroomIdNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the DC02_PositiveCapacity constraint of '<em>Classroom</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateClassroom_DC02_PositiveCapacity(Classroom classroom, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return classroom.DC02_PositiveCapacity(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEquipment(Equipment equipment, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(equipment, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(equipment, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEquipment_DC03_EquipmentIdNotEmpty(equipment, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC03_EquipmentIdNotEmpty constraint of '<em>Equipment</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEquipment_DC03_EquipmentIdNotEmpty(Equipment equipment, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return equipment.DC03_EquipmentIdNotEmpty(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProjector(Projector projector, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(projector, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(projector, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEquipment_DC03_EquipmentIdNotEmpty(projector, diagnostics, context);
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLight(Light light, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(light, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(light, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEquipment_DC03_EquipmentIdNotEmpty(light, diagnostics, context);
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateHVAC(HVAC hvac, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(hvac, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(hvac, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEquipment_DC03_EquipmentIdNotEmpty(hvac, diagnostics, context);
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor(Sensor sensor, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(sensor, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSensor_PositiveMeasurementInterval(sensor, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSensor_DC04_SensorIdNotEmpty(sensor, diagnostics, context);
		return result;
	}

	/**
	 * Validates the PositiveMeasurementInterval constraint of '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor_PositiveMeasurementInterval(Sensor sensor, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return sensor.PositiveMeasurementInterval(diagnostics, context);
	}

	/**
	 * Validates the DC04_SensorIdNotEmpty constraint of '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensor_DC04_SensorIdNotEmpty(Sensor sensor, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return sensor.DC04_SensorIdNotEmpty(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse(Course course, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(course, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(course, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateCourse_NonNegativeEnrollment(course, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NonNegativeEnrollment constraint of '<em>Course</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCourse_NonNegativeEnrollment(Course course, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return course.NonNegativeEnrollment(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSchedule(Schedule schedule, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(schedule, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(schedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSchedule_DC08_ScheduleValidity(schedule, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC08_ScheduleValidity constraint of '<em>Schedule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSchedule_DC08_ScheduleValidity(Schedule schedule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return schedule.DC08_ScheduleValidity(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomationRule(AutomationRule automationRule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(automationRule, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutomationRule_DC13_ActionTargetInClassroom(automationRule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAutomationRule_DC12_RuleCompleteness(automationRule, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC13_ActionTargetInClassroom constraint of '<em>Automation Rule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomationRule_DC13_ActionTargetInClassroom(AutomationRule automationRule,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return automationRule.DC13_ActionTargetInClassroom(diagnostics, context);
	}

	/**
	 * Validates the DC12_RuleCompleteness constraint of '<em>Automation Rule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomationRule_DC12_RuleCompleteness(AutomationRule automationRule,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return automationRule.DC12_RuleCompleteness(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCondition(Condition condition, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(condition, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonCondition(ComparisonCondition comparisonCondition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(comparisonCondition, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComparisonCondition_NonNegativeIlluminanceThreshold(comparisonCondition, diagnostics,
					context);
		if (result || diagnostics != null)
			result &= validateComparisonCondition_ValidPercentageThreshold(comparisonCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateComparisonCondition_NonNegativeOccupancyThreshold(comparisonCondition, diagnostics,
					context);
		return result;
	}

	/**
	 * Validates the NonNegativeIlluminanceThreshold constraint of '<em>Comparison Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonCondition_NonNegativeIlluminanceThreshold(ComparisonCondition comparisonCondition,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparisonCondition.NonNegativeIlluminanceThreshold(diagnostics, context);
	}

	/**
	 * Validates the ValidPercentageThreshold constraint of '<em>Comparison Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonCondition_ValidPercentageThreshold(ComparisonCondition comparisonCondition,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparisonCondition.ValidPercentageThreshold(diagnostics, context);
	}

	/**
	 * Validates the NonNegativeOccupancyThreshold constraint of '<em>Comparison Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonCondition_NonNegativeOccupancyThreshold(ComparisonCondition comparisonCondition,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return comparisonCondition.NonNegativeOccupancyThreshold(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAndCondition(AndCondition andCondition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(andCondition, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTemporalCondition(TemporalCondition temporalCondition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(temporalCondition, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(temporalCondition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTemporalCondition_PositiveDuration(temporalCondition, diagnostics, context);
		return result;
	}

	/**
	 * Validates the PositiveDuration constraint of '<em>Temporal Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTemporalCondition_PositiveDuration(TemporalCondition temporalCondition,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return temporalCondition.PositiveDuration(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction(Action action, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(action, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAction_NotifyHasMessage(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAction_DC13_ValidActionTarget(action, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAction_DC14_ValidHVACMode(action, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NotifyHasMessage constraint of '<em>Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction_NotifyHasMessage(Action action, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return action.NotifyHasMessage(diagnostics, context);
	}

	/**
	 * Validates the DC13_ValidActionTarget constraint of '<em>Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction_DC13_ValidActionTarget(Action action, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return action.DC13_ValidActionTarget(diagnostics, context);
	}

	/**
	 * Validates the DC14_ValidHVACMode constraint of '<em>Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction_DC14_ValidHVACMode(Action action, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return action.DC14_ValidHVACMode(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateNotificationService(NotificationService notificationService, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(notificationService, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation(Simulation simulation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(simulation, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSimulation_DC15_PositiveSimulationParameters(simulation, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSimulation_ValidStartTime(simulation, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DC15_PositiveSimulationParameters constraint of '<em>Simulation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation_DC15_PositiveSimulationParameters(Simulation simulation,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return simulation.DC15_PositiveSimulationParameters(diagnostics, context);
	}

	/**
	 * Validates the ValidStartTime constraint of '<em>Simulation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSimulation_ValidStartTime(Simulation simulation, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return simulation.ValidStartTime(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOperationalState(OperationalState operationalState, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateHVACMode(HVACMode hvacMode, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSensorType(SensorType sensorType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDayOfWeek(DayOfWeek dayOfWeek, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComparisonOperator(ComparisonOperator comparisonOperator, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateStateVariable(StateVariable stateVariable, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActionType(ActionType actionType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //ClassroomValidator
