/**
 */
package cmp453.group12.classroom.impl;

import cmp453.group12.classroom.Action;
import cmp453.group12.classroom.ActionType;
import cmp453.group12.classroom.AndCondition;
import cmp453.group12.classroom.AutomationRule;
import cmp453.group12.classroom.Classroom;
import cmp453.group12.classroom.ClassroomFactory;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.ComparisonCondition;
import cmp453.group12.classroom.ComparisonOperator;
import cmp453.group12.classroom.Condition;
import cmp453.group12.classroom.Course;
import cmp453.group12.classroom.DayOfWeek;
import cmp453.group12.classroom.Equipment;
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

import cmp453.group12.classroom.util.ClassroomValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ClassroomPackageImpl extends EPackageImpl implements ClassroomPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass smartClassroomSystemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass classroomEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass equipmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass projectorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass lightEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass hvacEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sensorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass courseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scheduleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass automationRuleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass conditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass comparisonConditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass andConditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass temporalConditionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass notificationServiceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass simulationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum operationalStateEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum hvacModeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum sensorTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum dayOfWeekEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum comparisonOperatorEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum stateVariableEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum actionTypeEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see cmp453.group12.classroom.ClassroomPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ClassroomPackageImpl() {
		super(eNS_URI, ClassroomFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ClassroomPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ClassroomPackage init() {
		if (isInited)
			return (ClassroomPackage) EPackage.Registry.INSTANCE.getEPackage(ClassroomPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredClassroomPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ClassroomPackageImpl theClassroomPackage = registeredClassroomPackage instanceof ClassroomPackageImpl
				? (ClassroomPackageImpl) registeredClassroomPackage
				: new ClassroomPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theClassroomPackage.createPackageContents();

		// Initialize created meta-data
		theClassroomPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theClassroomPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return ClassroomValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theClassroomPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ClassroomPackage.eNS_URI, theClassroomPackage);
		return theClassroomPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSmartClassroomSystem() {
		return smartClassroomSystemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSmartClassroomSystem_Name() {
		return (EAttribute) smartClassroomSystemEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSmartClassroomSystem_Classrooms() {
		return (EReference) smartClassroomSystemEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSmartClassroomSystem_Courses() {
		return (EReference) smartClassroomSystemEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSmartClassroomSystem_Simulation() {
		return (EReference) smartClassroomSystemEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSmartClassroomSystem_NotificationService() {
		return (EReference) smartClassroomSystemEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSmartClassroomSystem_Automationrules() {
		return (EReference) smartClassroomSystemEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSmartClassroomSystem__UniqueRuleName__DiagnosticChain_Map() {
		return smartClassroomSystemEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSmartClassroomSystem__UniqueCourseCode__DiagnosticChain_Map() {
		return smartClassroomSystemEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSmartClassroomSystem__DC01_UniqueClassroomId__DiagnosticChain_Map() {
		return smartClassroomSystemEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getClassroom() {
		return classroomEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Id() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Name() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Capacity() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getClassroom_Floor() {
		return (EAttribute) classroomEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getClassroom_Schedules() {
		return (EReference) classroomEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getClassroom_Equipments() {
		return (EReference) classroomEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getClassroom_Sensors() {
		return (EReference) classroomEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC10_EnrollmentCapacity__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC01_ClassroomIdNotEmpty__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getClassroom__DC09_NoScheduleConflict__DiagnosticChain_Map() {
		return classroomEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEquipment() {
		return equipmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_Id() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEquipment_State() {
		return (EAttribute) equipmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getEquipment__DC03_EquipmentIdNotEmpty__DiagnosticChain_Map() {
		return equipmentEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getProjector() {
		return projectorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLight() {
		return lightEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHVAC() {
		return hvacEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHVAC_Mode() {
		return (EAttribute) hvacEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSensor() {
		return sensorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_Id() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_Type() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSensor_MeasurementInterval() {
		return (EAttribute) sensorEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSensor__DC04_SensorIdNotEmpty__DiagnosticChain_Map() {
		return sensorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSensor__PositiveMeasurementInterval__DiagnosticChain_Map() {
		return sensorEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCourse() {
		return courseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_Code() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_Name() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCourse_RegisteredStudents() {
		return (EAttribute) courseEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCourse__NonNegativeEnrollment__DiagnosticChain_Map() {
		return courseEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSchedule() {
		return scheduleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSchedule_Day() {
		return (EAttribute) scheduleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSchedule_StartTime() {
		return (EAttribute) scheduleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSchedule_EndTime() {
		return (EAttribute) scheduleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSchedule_Course() {
		return (EReference) scheduleEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSchedule__DC08_ScheduleValidity__DiagnosticChain_Map() {
		return scheduleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAutomationRule() {
		return automationRuleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAutomationRule_Name() {
		return (EAttribute) automationRuleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Conditions() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Actions() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAutomationRule_Classroom() {
		return (EReference) automationRuleEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAutomationRule__DC12_RuleCompleteness__DiagnosticChain_Map() {
		return automationRuleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAutomationRule__DC13_ActionTargetInClassroom__DiagnosticChain_Map() {
		return automationRuleEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCondition() {
		return conditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getComparisonCondition() {
		return comparisonConditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparisonCondition_Variable() {
		return (EAttribute) comparisonConditionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparisonCondition_Operator() {
		return (EAttribute) comparisonConditionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComparisonCondition_Value() {
		return (EAttribute) comparisonConditionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparisonCondition__ValidPercentageThreshold__DiagnosticChain_Map() {
		return comparisonConditionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparisonCondition__NonNegativeOccupancyThreshold__DiagnosticChain_Map() {
		return comparisonConditionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getComparisonCondition__NonNegativeIlluminanceThreshold__DiagnosticChain_Map() {
		return comparisonConditionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAndCondition() {
		return andConditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAndCondition_Left() {
		return (EReference) andConditionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAndCondition_Right() {
		return (EReference) andConditionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTemporalCondition() {
		return temporalConditionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTemporalCondition_DurationMinutes() {
		return (EAttribute) temporalConditionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTemporalCondition_Condition() {
		return (EReference) temporalConditionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getTemporalCondition__PositiveDuration__DiagnosticChain_Map() {
		return temporalConditionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getAction() {
		return actionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAction_Type() {
		return (EAttribute) actionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAction_TargetMode() {
		return (EAttribute) actionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getAction_Message() {
		return (EAttribute) actionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAction_TargetEquipment() {
		return (EReference) actionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getAction_TargetNotificationService() {
		return (EReference) actionEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAction__DC13_ValidActionTarget__DiagnosticChain_Map() {
		return actionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAction__DC14_ValidHVACMode__DiagnosticChain_Map() {
		return actionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getAction__NotifyHasMessage__DiagnosticChain_Map() {
		return actionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getNotificationService() {
		return notificationServiceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNotificationService_Name() {
		return (EAttribute) notificationServiceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSimulation() {
		return simulationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_StartTime() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_Duration() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSimulation_TimeInterval() {
		return (EAttribute) simulationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSimulation_Classroom() {
		return (EReference) simulationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSimulation__ValidStartTime__DiagnosticChain_Map() {
		return simulationEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSimulation__DC15_PositiveSimulationParameters__DiagnosticChain_Map() {
		return simulationEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOperationalState() {
		return operationalStateEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getHVACMode() {
		return hvacModeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSensorType() {
		return sensorTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getDayOfWeek() {
		return dayOfWeekEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getComparisonOperator() {
		return comparisonOperatorEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getStateVariable() {
		return stateVariableEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getActionType() {
		return actionTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ClassroomFactory getClassroomFactory() {
		return (ClassroomFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		smartClassroomSystemEClass = createEClass(SMART_CLASSROOM_SYSTEM);
		createEAttribute(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__NAME);
		createEReference(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__CLASSROOMS);
		createEReference(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__COURSES);
		createEReference(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__SIMULATION);
		createEReference(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE);
		createEReference(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES);
		createEOperation(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM___UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP);
		createEOperation(smartClassroomSystemEClass, SMART_CLASSROOM_SYSTEM___UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP);
		createEOperation(smartClassroomSystemEClass,
				SMART_CLASSROOM_SYSTEM___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP);

		classroomEClass = createEClass(CLASSROOM);
		createEAttribute(classroomEClass, CLASSROOM__ID);
		createEAttribute(classroomEClass, CLASSROOM__NAME);
		createEAttribute(classroomEClass, CLASSROOM__CAPACITY);
		createEAttribute(classroomEClass, CLASSROOM__FLOOR);
		createEReference(classroomEClass, CLASSROOM__SCHEDULES);
		createEReference(classroomEClass, CLASSROOM__EQUIPMENTS);
		createEReference(classroomEClass, CLASSROOM__SENSORS);
		createEOperation(classroomEClass, CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC10_ENROLLMENT_CAPACITY__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC01_CLASSROOM_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP);
		createEOperation(classroomEClass, CLASSROOM___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP);

		equipmentEClass = createEClass(EQUIPMENT);
		createEAttribute(equipmentEClass, EQUIPMENT__ID);
		createEAttribute(equipmentEClass, EQUIPMENT__STATE);
		createEOperation(equipmentEClass, EQUIPMENT___DC03_EQUIPMENT_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);

		projectorEClass = createEClass(PROJECTOR);

		lightEClass = createEClass(LIGHT);

		hvacEClass = createEClass(HVAC);
		createEAttribute(hvacEClass, HVAC__MODE);

		sensorEClass = createEClass(SENSOR);
		createEAttribute(sensorEClass, SENSOR__ID);
		createEAttribute(sensorEClass, SENSOR__TYPE);
		createEAttribute(sensorEClass, SENSOR__MEASUREMENT_INTERVAL);
		createEOperation(sensorEClass, SENSOR___DC04_SENSOR_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(sensorEClass, SENSOR___POSITIVE_MEASUREMENT_INTERVAL__DIAGNOSTICCHAIN_MAP);

		courseEClass = createEClass(COURSE);
		createEAttribute(courseEClass, COURSE__CODE);
		createEAttribute(courseEClass, COURSE__NAME);
		createEAttribute(courseEClass, COURSE__REGISTERED_STUDENTS);
		createEOperation(courseEClass, COURSE___NON_NEGATIVE_ENROLLMENT__DIAGNOSTICCHAIN_MAP);

		scheduleEClass = createEClass(SCHEDULE);
		createEAttribute(scheduleEClass, SCHEDULE__DAY);
		createEAttribute(scheduleEClass, SCHEDULE__START_TIME);
		createEAttribute(scheduleEClass, SCHEDULE__END_TIME);
		createEReference(scheduleEClass, SCHEDULE__COURSE);
		createEOperation(scheduleEClass, SCHEDULE___DC08_SCHEDULE_VALIDITY__DIAGNOSTICCHAIN_MAP);

		automationRuleEClass = createEClass(AUTOMATION_RULE);
		createEAttribute(automationRuleEClass, AUTOMATION_RULE__NAME);
		createEReference(automationRuleEClass, AUTOMATION_RULE__CONDITIONS);
		createEReference(automationRuleEClass, AUTOMATION_RULE__ACTIONS);
		createEReference(automationRuleEClass, AUTOMATION_RULE__CLASSROOM);
		createEOperation(automationRuleEClass, AUTOMATION_RULE___DC12_RULE_COMPLETENESS__DIAGNOSTICCHAIN_MAP);
		createEOperation(automationRuleEClass, AUTOMATION_RULE___DC13_ACTION_TARGET_IN_CLASSROOM__DIAGNOSTICCHAIN_MAP);

		conditionEClass = createEClass(CONDITION);

		comparisonConditionEClass = createEClass(COMPARISON_CONDITION);
		createEAttribute(comparisonConditionEClass, COMPARISON_CONDITION__VARIABLE);
		createEAttribute(comparisonConditionEClass, COMPARISON_CONDITION__OPERATOR);
		createEAttribute(comparisonConditionEClass, COMPARISON_CONDITION__VALUE);
		createEOperation(comparisonConditionEClass,
				COMPARISON_CONDITION___VALID_PERCENTAGE_THRESHOLD__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonConditionEClass,
				COMPARISON_CONDITION___NON_NEGATIVE_OCCUPANCY_THRESHOLD__DIAGNOSTICCHAIN_MAP);
		createEOperation(comparisonConditionEClass,
				COMPARISON_CONDITION___NON_NEGATIVE_ILLUMINANCE_THRESHOLD__DIAGNOSTICCHAIN_MAP);

		andConditionEClass = createEClass(AND_CONDITION);
		createEReference(andConditionEClass, AND_CONDITION__LEFT);
		createEReference(andConditionEClass, AND_CONDITION__RIGHT);

		temporalConditionEClass = createEClass(TEMPORAL_CONDITION);
		createEAttribute(temporalConditionEClass, TEMPORAL_CONDITION__DURATION_MINUTES);
		createEReference(temporalConditionEClass, TEMPORAL_CONDITION__CONDITION);
		createEOperation(temporalConditionEClass, TEMPORAL_CONDITION___POSITIVE_DURATION__DIAGNOSTICCHAIN_MAP);

		actionEClass = createEClass(ACTION);
		createEAttribute(actionEClass, ACTION__TYPE);
		createEAttribute(actionEClass, ACTION__TARGET_MODE);
		createEAttribute(actionEClass, ACTION__MESSAGE);
		createEReference(actionEClass, ACTION__TARGET_EQUIPMENT);
		createEReference(actionEClass, ACTION__TARGET_NOTIFICATION_SERVICE);
		createEOperation(actionEClass, ACTION___DC13_VALID_ACTION_TARGET__DIAGNOSTICCHAIN_MAP);
		createEOperation(actionEClass, ACTION___DC14_VALID_HVAC_MODE__DIAGNOSTICCHAIN_MAP);
		createEOperation(actionEClass, ACTION___NOTIFY_HAS_MESSAGE__DIAGNOSTICCHAIN_MAP);

		notificationServiceEClass = createEClass(NOTIFICATION_SERVICE);
		createEAttribute(notificationServiceEClass, NOTIFICATION_SERVICE__NAME);

		simulationEClass = createEClass(SIMULATION);
		createEAttribute(simulationEClass, SIMULATION__START_TIME);
		createEAttribute(simulationEClass, SIMULATION__DURATION);
		createEAttribute(simulationEClass, SIMULATION__TIME_INTERVAL);
		createEReference(simulationEClass, SIMULATION__CLASSROOM);
		createEOperation(simulationEClass, SIMULATION___VALID_START_TIME__DIAGNOSTICCHAIN_MAP);
		createEOperation(simulationEClass, SIMULATION___DC15_POSITIVE_SIMULATION_PARAMETERS__DIAGNOSTICCHAIN_MAP);

		// Create enums
		operationalStateEEnum = createEEnum(OPERATIONAL_STATE);
		hvacModeEEnum = createEEnum(HVAC_MODE);
		sensorTypeEEnum = createEEnum(SENSOR_TYPE);
		dayOfWeekEEnum = createEEnum(DAY_OF_WEEK);
		comparisonOperatorEEnum = createEEnum(COMPARISON_OPERATOR);
		stateVariableEEnum = createEEnum(STATE_VARIABLE);
		actionTypeEEnum = createEEnum(ACTION_TYPE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		projectorEClass.getESuperTypes().add(this.getEquipment());
		lightEClass.getESuperTypes().add(this.getEquipment());
		hvacEClass.getESuperTypes().add(this.getEquipment());
		comparisonConditionEClass.getESuperTypes().add(this.getCondition());
		andConditionEClass.getESuperTypes().add(this.getCondition());
		temporalConditionEClass.getESuperTypes().add(this.getCondition());

		// Initialize classes, features, and operations; add parameters
		initEClass(smartClassroomSystemEClass, SmartClassroomSystem.class, "SmartClassroomSystem", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSmartClassroomSystem_Name(), ecorePackage.getEString(), "name", null, 1, 1,
				SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSmartClassroomSystem_Classrooms(), this.getClassroom(), null, "classrooms", null, 0, -1,
				SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSmartClassroomSystem_Courses(), this.getCourse(), null, "courses", null, 0, -1,
				SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSmartClassroomSystem_Simulation(), this.getSimulation(), null, "simulation", null, 0, 1,
				SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSmartClassroomSystem_NotificationService(), this.getNotificationService(), null,
				"notificationService", null, 0, 1, SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE,
				IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSmartClassroomSystem_Automationrules(), this.getAutomationRule(), null, "automationrules",
				null, 0, -1, SmartClassroomSystem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE,
				!IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getSmartClassroomSystem__UniqueRuleName__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "UniqueRuleName", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSmartClassroomSystem__UniqueCourseCode__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "UniqueCourseCode", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSmartClassroomSystem__DC01_UniqueClassroomId__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC01_UniqueClassroomId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(classroomEClass, Classroom.class, "Classroom", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getClassroom_Id(), ecorePackage.getEString(), "id", null, 1, 1, Classroom.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Name(), ecorePackage.getEString(), "name", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Capacity(), ecorePackage.getEInt(), "capacity", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getClassroom_Floor(), ecorePackage.getEInt(), "floor", null, 1, 1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getClassroom_Schedules(), this.getSchedule(), null, "schedules", null, 0, -1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getClassroom_Equipments(), this.getEquipment(), null, "equipments", null, 0, -1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getClassroom_Sensors(), this.getSensor(), null, "sensors", null, 0, -1, Classroom.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC04_UniqueSensorId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC03_UniqueEquipmentId", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC10_EnrollmentCapacity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC10_EnrollmentCapacity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC01_ClassroomIdNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC01_ClassroomIdNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC02_PositiveCapacity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getClassroom__DC09_NoScheduleConflict__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC09_NoScheduleConflict", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(equipmentEClass, Equipment.class, "Equipment", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEquipment_Id(), ecorePackage.getEString(), "id", null, 1, 1, Equipment.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEquipment_State(), this.getOperationalState(), "state", null, 1, 1, Equipment.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getEquipment__DC03_EquipmentIdNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC03_EquipmentIdNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(projectorEClass, Projector.class, "Projector", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(lightEClass, Light.class, "Light", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(hvacEClass, cmp453.group12.classroom.HVAC.class, "HVAC", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHVAC_Mode(), this.getHVACMode(), "mode", null, 1, 1, cmp453.group12.classroom.HVAC.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sensorEClass, Sensor.class, "Sensor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSensor_Id(), ecorePackage.getEString(), "id", null, 1, 1, Sensor.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSensor_Type(), this.getSensorType(), "type", null, 1, 1, Sensor.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSensor_MeasurementInterval(), ecorePackage.getEInt(), "measurementInterval", null, 1, 1,
				Sensor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSensor__DC04_SensorIdNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC04_SensorIdNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSensor__PositiveMeasurementInterval__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveMeasurementInterval", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(courseEClass, Course.class, "Course", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCourse_Code(), ecorePackage.getEString(), "code", null, 1, 1, Course.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCourse_Name(), ecorePackage.getEString(), "name", null, 1, 1, Course.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCourse_RegisteredStudents(), ecorePackage.getEInt(), "registeredStudents", null, 1, 1,
				Course.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		op = initEOperation(getCourse__NonNegativeEnrollment__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NonNegativeEnrollment", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(scheduleEClass, Schedule.class, "Schedule", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSchedule_Day(), this.getDayOfWeek(), "day", null, 1, 1, Schedule.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSchedule_StartTime(), ecorePackage.getEInt(), "startTime", null, 1, 1, Schedule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSchedule_EndTime(), ecorePackage.getEInt(), "endTime", null, 1, 1, Schedule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSchedule_Course(), this.getCourse(), null, "course", null, 1, 1, Schedule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSchedule__DC08_ScheduleValidity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC08_ScheduleValidity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(automationRuleEClass, AutomationRule.class, "AutomationRule", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAutomationRule_Name(), ecorePackage.getEString(), "name", null, 1, 1, AutomationRule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Conditions(), this.getCondition(), null, "conditions", null, 1, -1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Actions(), this.getAction(), null, "actions", null, 1, -1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAutomationRule_Classroom(), this.getClassroom(), null, "classroom", null, 1, 1,
				AutomationRule.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getAutomationRule__DC12_RuleCompleteness__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC12_RuleCompleteness", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getAutomationRule__DC13_ActionTargetInClassroom__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC13_ActionTargetInClassroom", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(conditionEClass, Condition.class, "Condition", IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);

		initEClass(comparisonConditionEClass, ComparisonCondition.class, "ComparisonCondition", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getComparisonCondition_Variable(), this.getStateVariable(), "variable", null, 1, 1,
				ComparisonCondition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComparisonCondition_Operator(), this.getComparisonOperator(), "operator", null, 1, 1,
				ComparisonCondition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComparisonCondition_Value(), ecorePackage.getEDouble(), "value", null, 1, 1,
				ComparisonCondition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getComparisonCondition__ValidPercentageThreshold__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "ValidPercentageThreshold", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparisonCondition__NonNegativeOccupancyThreshold__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "NonNegativeOccupancyThreshold", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getComparisonCondition__NonNegativeIlluminanceThreshold__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "NonNegativeIlluminanceThreshold", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(andConditionEClass, AndCondition.class, "AndCondition", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAndCondition_Left(), this.getCondition(), null, "left", null, 1, 1, AndCondition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAndCondition_Right(), this.getCondition(), null, "right", null, 1, 1, AndCondition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(temporalConditionEClass, TemporalCondition.class, "TemporalCondition", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTemporalCondition_DurationMinutes(), ecorePackage.getEInt(), "durationMinutes", null, 1, 1,
				TemporalCondition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getTemporalCondition_Condition(), this.getCondition(), null, "condition", null, 1, 1,
				TemporalCondition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getTemporalCondition__PositiveDuration__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveDuration", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(actionEClass, Action.class, "Action", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAction_Type(), this.getActionType(), "type", null, 1, 1, Action.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAction_TargetMode(), this.getHVACMode(), "targetMode", null, 0, 1, Action.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAction_Message(), ecorePackage.getEString(), "message", null, 0, 1, Action.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAction_TargetEquipment(), this.getEquipment(), null, "targetEquipment", null, 0, 1,
				Action.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAction_TargetNotificationService(), this.getNotificationService(), null,
				"targetNotificationService", null, 0, 1, Action.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getAction__DC13_ValidActionTarget__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC13_ValidActionTarget", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getAction__DC14_ValidHVACMode__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"DC14_ValidHVACMode", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getAction__NotifyHasMessage__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NotifyHasMessage", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(notificationServiceEClass, NotificationService.class, "NotificationService", !IS_ABSTRACT,
				!IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNotificationService_Name(), ecorePackage.getEString(), "name", null, 1, 1,
				NotificationService.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(simulationEClass, Simulation.class, "Simulation", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSimulation_StartTime(), ecorePackage.getEInt(), "startTime", null, 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSimulation_Duration(), ecorePackage.getEInt(), "duration", null, 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSimulation_TimeInterval(), ecorePackage.getEInt(), "timeInterval", "5", 1, 1,
				Simulation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getSimulation_Classroom(), this.getClassroom(), null, "classroom", null, 1, 1, Simulation.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSimulation__ValidStartTime__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"ValidStartTime", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSimulation__DC15_PositiveSimulationParameters__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "DC15_PositiveSimulationParameters", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(operationalStateEEnum, OperationalState.class, "OperationalState");
		addEEnumLiteral(operationalStateEEnum, OperationalState.INACTIVE);
		addEEnumLiteral(operationalStateEEnum, OperationalState.ACTIVE);

		initEEnum(hvacModeEEnum, HVACMode.class, "HVACMode");
		addEEnumLiteral(hvacModeEEnum, HVACMode.OFF);
		addEEnumLiteral(hvacModeEEnum, HVACMode.HEATING);
		addEEnumLiteral(hvacModeEEnum, HVACMode.COOLING);
		addEEnumLiteral(hvacModeEEnum, HVACMode.AUTOMATIC);

		initEEnum(sensorTypeEEnum, SensorType.class, "SensorType");
		addEEnumLiteral(sensorTypeEEnum, SensorType.OCCUPANCY);
		addEEnumLiteral(sensorTypeEEnum, SensorType.TEMPERATURE);
		addEEnumLiteral(sensorTypeEEnum, SensorType.ILLUMINANCE);

		initEEnum(dayOfWeekEEnum, DayOfWeek.class, "DayOfWeek");
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.MONDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.TUESDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.WEDNESDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.THURSDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.FRIDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.SATURDAY);
		addEEnumLiteral(dayOfWeekEEnum, DayOfWeek.SUNDAY);

		initEEnum(comparisonOperatorEEnum, ComparisonOperator.class, "ComparisonOperator");
		addEEnumLiteral(comparisonOperatorEEnum, ComparisonOperator.EQUAL);
		addEEnumLiteral(comparisonOperatorEEnum, ComparisonOperator.GREATER_THAN);
		addEEnumLiteral(comparisonOperatorEEnum, ComparisonOperator.LESS_THAN);

		initEEnum(stateVariableEEnum, StateVariable.class, "StateVariable");
		addEEnumLiteral(stateVariableEEnum, StateVariable.OCCUPANCY);
		addEEnumLiteral(stateVariableEEnum, StateVariable.TEMPERATURE);
		addEEnumLiteral(stateVariableEEnum, StateVariable.ILLUMINANCE);
		addEEnumLiteral(stateVariableEEnum, StateVariable.OCCUPANCY_PERCENTAGE);

		initEEnum(actionTypeEEnum, ActionType.class, "ActionType");
		addEEnumLiteral(actionTypeEEnum, ActionType.TURN_ON);
		addEEnumLiteral(actionTypeEEnum, ActionType.TURN_OFF);
		addEEnumLiteral(actionTypeEEnum, ActionType.SET_MODE);
		addEEnumLiteral(actionTypeEEnum, ActionType.NOTIFY);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(smartClassroomSystemEClass, source, new String[] { "constraints", "DC01_UniqueClassroomId" });
		addAnnotation(classroomEClass, source, new String[] { "constraints", "DC09_NoScheduleConflict" });
		addAnnotation(equipmentEClass, source, new String[] { "constraints", "DC03_EquipmentIdNotEmpty" });
		addAnnotation(sensorEClass, source, new String[] { "constraints", "PositiveMeasurementInterval" });
		addAnnotation(courseEClass, source, new String[] { "constraints", "NonNegativeEnrollment" });
		addAnnotation(scheduleEClass, source, new String[] { "constraints", "DC08_ScheduleValidity" });
		addAnnotation(automationRuleEClass, source, new String[] { "constraints", "DC13_ActionTargetInClassroom" });
		addAnnotation(comparisonConditionEClass, source,
				new String[] { "constraints", "NonNegativeIlluminanceThreshold" });
		addAnnotation(temporalConditionEClass, source, new String[] { "constraints", "PositiveDuration" });
		addAnnotation(actionEClass, source, new String[] { "constraints", "NotifyHasMessage" });
		addAnnotation(simulationEClass, source, new String[] { "constraints", "DC15_PositiveSimulationParameters" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getSmartClassroomSystem__UniqueRuleName__DiagnosticChain_Map(), source,
				new String[] { "body", "automationrules->isUnique(name)" });
		addAnnotation(getSmartClassroomSystem__UniqueCourseCode__DiagnosticChain_Map(), source,
				new String[] { "body", "courses->isUnique(code)" });
		addAnnotation(getSmartClassroomSystem__DC01_UniqueClassroomId__DiagnosticChain_Map(), source,
				new String[] { "body", "classrooms->isUnique(id)" });
		addAnnotation(getClassroom__DC04_UniqueSensorId__DiagnosticChain_Map(), source,
				new String[] { "body", "sensors->isUnique(s | s.id)" });
		addAnnotation(getClassroom__DC03_UniqueEquipmentId__DiagnosticChain_Map(), source,
				new String[] { "body", "equipments->isUnique(e | e.id)" });
		addAnnotation(getClassroom__DC10_EnrollmentCapacity__DiagnosticChain_Map(), source, new String[] { "body",
				"schedules->forAll(s | s.course <> null implies s.course.registeredStudents <= self.capacity)" });
		addAnnotation(getClassroom__DC01_ClassroomIdNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "id <> null and id.size() > 0" });
		addAnnotation(getClassroom__DC02_PositiveCapacity__DiagnosticChain_Map(), source,
				new String[] { "body", "capacity > 0" });
		addAnnotation(getClassroom__DC09_NoScheduleConflict__DiagnosticChain_Map(), source, new String[] { "body",
				"schedules->forAll(s1, s2 | (s1 <> s2 and s1.day = s2.day) implies (s1.endTime <= s2.startTime or s2.endTime <= s1.startTime))" });
		addAnnotation(getEquipment__DC03_EquipmentIdNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "id <> null and id.size() > 0" });
		addAnnotation(getSensor__DC04_SensorIdNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "id <> null and id.size() > 0" });
		addAnnotation(getSensor__PositiveMeasurementInterval__DiagnosticChain_Map(), source,
				new String[] { "body", "measurementInterval > 0" });
		addAnnotation(getCourse__NonNegativeEnrollment__DiagnosticChain_Map(), source,
				new String[] { "body", "registeredStudents >= 0" });
		addAnnotation(getSchedule__DC08_ScheduleValidity__DiagnosticChain_Map(), source,
				new String[] { "body", "startTime >= 0 and endTime <= 1440 and startTime < endTime" });
		addAnnotation(getAutomationRule__DC12_RuleCompleteness__DiagnosticChain_Map(), source,
				new String[] { "body", "conditions->notEmpty() and actions->notEmpty()" });
		addAnnotation(getAutomationRule__DC13_ActionTargetInClassroom__DiagnosticChain_Map(), source, new String[] {
				"body",
				"classroom <> null implies actions->forAll(a | a.targetEquipment <> null implies classroom.equipments->includes(a.targetEquipment))" });
		addAnnotation(getComparisonCondition__ValidPercentageThreshold__DiagnosticChain_Map(), source, new String[] {
				"body", "variable = StateVariable::OCCUPANCY_PERCENTAGE implies (value >= 0 and value <= 100)" });
		addAnnotation(getComparisonCondition__NonNegativeOccupancyThreshold__DiagnosticChain_Map(), source,
				new String[] { "body", "variable = StateVariable::OCCUPANCY implies value >= 0" });
		addAnnotation(getComparisonCondition__NonNegativeIlluminanceThreshold__DiagnosticChain_Map(), source,
				new String[] { "body", "variable = StateVariable::ILLUMINANCE implies value >= 0" });
		addAnnotation(getTemporalCondition__PositiveDuration__DiagnosticChain_Map(), source,
				new String[] { "body", "durationMinutes > 0" });
		addAnnotation(getAction__DC13_ValidActionTarget__DiagnosticChain_Map(), source, new String[] { "body",
				"(type <> ActionType::NOTIFY implies (targetEquipment <> null and targetNotificationService = null)) and (type = ActionType::NOTIFY implies (targetNotificationService <> null and targetEquipment = null))" });
		addAnnotation(getAction__DC14_ValidHVACMode__DiagnosticChain_Map(), source, new String[] { "body",
				"type = ActionType::SET_MODE implies (targetEquipment <> null and targetEquipment.oclIsKindOf(HVAC))" });
		addAnnotation(getAction__NotifyHasMessage__DiagnosticChain_Map(), source,
				new String[] { "body", "type = ActionType::NOTIFY implies (message <> null and message.size() > 0)" });
		addAnnotation(getSimulation__ValidStartTime__DiagnosticChain_Map(), source,
				new String[] { "body", "startTime >= 0 and startTime < 1440" });
		addAnnotation(getSimulation__DC15_PositiveSimulationParameters__DiagnosticChain_Map(), source,
				new String[] { "body", "duration > 0 and timeInterval > 0" });
	}

} //ClassroomPackageImpl
