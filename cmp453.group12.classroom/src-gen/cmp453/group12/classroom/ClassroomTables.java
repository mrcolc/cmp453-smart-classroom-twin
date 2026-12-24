/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /cmp453.group12.classroom/model/classroom.ecore
 * using:
 *   /cmp453.group12.classroom/model/classroom.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package cmp453.group12.classroom;

// import cmp453.group12.classroom.ClassroomPackage;
// import cmp453.group12.classroom.ClassroomTables;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorType;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * ClassroomTables provides the dispatch tables for the classroom for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class ClassroomTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(ClassroomPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom = IdManager.getNsURIPackageId("http://www.hacettepe.edu.tr/cmp453/group12/classroom", null, ClassroomPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Action = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Action", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_AndCondition = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("AndCondition", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_AutomationRule = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("AutomationRule", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = ClassroomTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Classroom = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Classroom", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ComparisonCondition = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("ComparisonCondition", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Condition = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Condition", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Course = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Course", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Equipment = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Equipment", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_HVAC = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("HVAC", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_NotificationService = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("NotificationService", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Schedule = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Schedule", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Sensor = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Sensor", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Simulation = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("Simulation", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_SmartClassroomSystem = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("SmartClassroomSystem", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_TemporalCondition = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getClassId("TemporalCondition", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = ClassroomTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = ClassroomTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_ActionType = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("ActionType");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_ComparisonOperator = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("ComparisonOperator");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_DayOfWeek = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("DayOfWeek");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_HVACMode = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("HVACMode");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_OperationalState = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("OperationalState");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_SensorType = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("SensorType");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_StateVariable = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group12_s_classroom.getEnumerationId("StateVariable");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_100 = ValueUtil.integerValueOf("100");
	public static final /*@NonInvalid*/ IntegerValue INT_1440 = ValueUtil.integerValueOf("1440");
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Action = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_Action, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_AutomationRule = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_AutomationRule, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Schedule = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_Schedule, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Simulation = TypeId.BAG.getSpecializedId(ClassroomTables.CLSSid_Simulation, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_ILLUMINANCE = ClassroomTables.ENUMid_StateVariable.getEnumerationLiteralId("ILLUMINANCE");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_NOTIFY = ClassroomTables.ENUMid_ActionType.getEnumerationLiteralId("NOTIFY");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_OCCUPANCY = ClassroomTables.ENUMid_StateVariable.getEnumerationLiteralId("OCCUPANCY");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_OCCUPANCY_PERCENTAGE = ClassroomTables.ENUMid_StateVariable.getEnumerationLiteralId("OCCUPANCY_PERCENTAGE");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_SET_MODE = ClassroomTables.ENUMid_ActionType.getEnumerationLiteralId("SET_MODE");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Action = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Action, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_AutomationRule = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_AutomationRule, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Classroom = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Classroom, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Condition = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Condition, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Course = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Course, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Equipment = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Equipment, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Schedule = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Schedule, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Sensor = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Sensor, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			ClassroomTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Action = new EcoreExecutorType(ClassroomPackage.Literals.ACTION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _ActionType = new EcoreExecutorEnumeration(ClassroomPackage.Literals.ACTION_TYPE, PACKAGE, 0);
		public static final EcoreExecutorType _AndCondition = new EcoreExecutorType(ClassroomPackage.Literals.AND_CONDITION, PACKAGE, 0);
		public static final EcoreExecutorType _AutomationRule = new EcoreExecutorType(ClassroomPackage.Literals.AUTOMATION_RULE, PACKAGE, 0);
		public static final EcoreExecutorType _Classroom = new EcoreExecutorType(ClassroomPackage.Literals.CLASSROOM, PACKAGE, 0);
		public static final EcoreExecutorType _ComparisonCondition = new EcoreExecutorType(ClassroomPackage.Literals.COMPARISON_CONDITION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _ComparisonOperator = new EcoreExecutorEnumeration(ClassroomPackage.Literals.COMPARISON_OPERATOR, PACKAGE, 0);
		public static final EcoreExecutorType _Condition = new EcoreExecutorType(ClassroomPackage.Literals.CONDITION, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _Course = new EcoreExecutorType(ClassroomPackage.Literals.COURSE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _DayOfWeek = new EcoreExecutorEnumeration(ClassroomPackage.Literals.DAY_OF_WEEK, PACKAGE, 0);
		public static final EcoreExecutorType _Equipment = new EcoreExecutorType(ClassroomPackage.Literals.EQUIPMENT, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _HVAC = new EcoreExecutorType(ClassroomPackage.Literals.HVAC, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _HVACMode = new EcoreExecutorEnumeration(ClassroomPackage.Literals.HVAC_MODE, PACKAGE, 0);
		public static final EcoreExecutorType _Light = new EcoreExecutorType(ClassroomPackage.Literals.LIGHT, PACKAGE, 0);
		public static final EcoreExecutorType _NotificationService = new EcoreExecutorType(ClassroomPackage.Literals.NOTIFICATION_SERVICE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _OperationalState = new EcoreExecutorEnumeration(ClassroomPackage.Literals.OPERATIONAL_STATE, PACKAGE, 0);
		public static final EcoreExecutorType _Projector = new EcoreExecutorType(ClassroomPackage.Literals.PROJECTOR, PACKAGE, 0);
		public static final EcoreExecutorType _Schedule = new EcoreExecutorType(ClassroomPackage.Literals.SCHEDULE, PACKAGE, 0);
		public static final EcoreExecutorType _Sensor = new EcoreExecutorType(ClassroomPackage.Literals.SENSOR, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _SensorType = new EcoreExecutorEnumeration(ClassroomPackage.Literals.SENSOR_TYPE, PACKAGE, 0);
		public static final EcoreExecutorType _Simulation = new EcoreExecutorType(ClassroomPackage.Literals.SIMULATION, PACKAGE, 0);
		public static final EcoreExecutorType _SmartClassroomSystem = new EcoreExecutorType(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _StateVariable = new EcoreExecutorEnumeration(ClassroomPackage.Literals.STATE_VARIABLE, PACKAGE, 0);
		public static final EcoreExecutorType _TemporalCondition = new EcoreExecutorType(ClassroomPackage.Literals.TEMPORAL_CONDITION, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Action,
			_ActionType,
			_AndCondition,
			_AutomationRule,
			_Classroom,
			_ComparisonCondition,
			_ComparisonOperator,
			_Condition,
			_Course,
			_DayOfWeek,
			_Equipment,
			_HVAC,
			_HVACMode,
			_Light,
			_NotificationService,
			_OperationalState,
			_Projector,
			_Schedule,
			_Sensor,
			_SensorType,
			_Simulation,
			_SmartClassroomSystem,
			_StateVariable,
			_TemporalCondition
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Action__Action = new ExecutorFragment(Types._Action, ClassroomTables.Types._Action);
		private static final ExecutorFragment _Action__OclAny = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Action__OclElement = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ActionType__ActionType = new ExecutorFragment(Types._ActionType, ClassroomTables.Types._ActionType);
		private static final ExecutorFragment _ActionType__OclAny = new ExecutorFragment(Types._ActionType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ActionType__OclElement = new ExecutorFragment(Types._ActionType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ActionType__OclEnumeration = new ExecutorFragment(Types._ActionType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _ActionType__OclType = new ExecutorFragment(Types._ActionType, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _AndCondition__AndCondition = new ExecutorFragment(Types._AndCondition, ClassroomTables.Types._AndCondition);
		private static final ExecutorFragment _AndCondition__Condition = new ExecutorFragment(Types._AndCondition, ClassroomTables.Types._Condition);
		private static final ExecutorFragment _AndCondition__OclAny = new ExecutorFragment(Types._AndCondition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _AndCondition__OclElement = new ExecutorFragment(Types._AndCondition, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _AutomationRule__AutomationRule = new ExecutorFragment(Types._AutomationRule, ClassroomTables.Types._AutomationRule);
		private static final ExecutorFragment _AutomationRule__OclAny = new ExecutorFragment(Types._AutomationRule, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _AutomationRule__OclElement = new ExecutorFragment(Types._AutomationRule, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Classroom__Classroom = new ExecutorFragment(Types._Classroom, ClassroomTables.Types._Classroom);
		private static final ExecutorFragment _Classroom__OclAny = new ExecutorFragment(Types._Classroom, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Classroom__OclElement = new ExecutorFragment(Types._Classroom, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ComparisonCondition__ComparisonCondition = new ExecutorFragment(Types._ComparisonCondition, ClassroomTables.Types._ComparisonCondition);
		private static final ExecutorFragment _ComparisonCondition__Condition = new ExecutorFragment(Types._ComparisonCondition, ClassroomTables.Types._Condition);
		private static final ExecutorFragment _ComparisonCondition__OclAny = new ExecutorFragment(Types._ComparisonCondition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ComparisonCondition__OclElement = new ExecutorFragment(Types._ComparisonCondition, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ComparisonOperator__ComparisonOperator = new ExecutorFragment(Types._ComparisonOperator, ClassroomTables.Types._ComparisonOperator);
		private static final ExecutorFragment _ComparisonOperator__OclAny = new ExecutorFragment(Types._ComparisonOperator, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ComparisonOperator__OclElement = new ExecutorFragment(Types._ComparisonOperator, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ComparisonOperator__OclEnumeration = new ExecutorFragment(Types._ComparisonOperator, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _ComparisonOperator__OclType = new ExecutorFragment(Types._ComparisonOperator, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Condition__Condition = new ExecutorFragment(Types._Condition, ClassroomTables.Types._Condition);
		private static final ExecutorFragment _Condition__OclAny = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Condition__OclElement = new ExecutorFragment(Types._Condition, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Course__Course = new ExecutorFragment(Types._Course, ClassroomTables.Types._Course);
		private static final ExecutorFragment _Course__OclAny = new ExecutorFragment(Types._Course, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Course__OclElement = new ExecutorFragment(Types._Course, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _DayOfWeek__DayOfWeek = new ExecutorFragment(Types._DayOfWeek, ClassroomTables.Types._DayOfWeek);
		private static final ExecutorFragment _DayOfWeek__OclAny = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _DayOfWeek__OclElement = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _DayOfWeek__OclEnumeration = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _DayOfWeek__OclType = new ExecutorFragment(Types._DayOfWeek, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Equipment__Equipment = new ExecutorFragment(Types._Equipment, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Equipment__OclAny = new ExecutorFragment(Types._Equipment, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Equipment__OclElement = new ExecutorFragment(Types._Equipment, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _HVAC__Equipment = new ExecutorFragment(Types._HVAC, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _HVAC__HVAC = new ExecutorFragment(Types._HVAC, ClassroomTables.Types._HVAC);
		private static final ExecutorFragment _HVAC__OclAny = new ExecutorFragment(Types._HVAC, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _HVAC__OclElement = new ExecutorFragment(Types._HVAC, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _HVACMode__HVACMode = new ExecutorFragment(Types._HVACMode, ClassroomTables.Types._HVACMode);
		private static final ExecutorFragment _HVACMode__OclAny = new ExecutorFragment(Types._HVACMode, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _HVACMode__OclElement = new ExecutorFragment(Types._HVACMode, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _HVACMode__OclEnumeration = new ExecutorFragment(Types._HVACMode, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _HVACMode__OclType = new ExecutorFragment(Types._HVACMode, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Light__Equipment = new ExecutorFragment(Types._Light, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Light__Light = new ExecutorFragment(Types._Light, ClassroomTables.Types._Light);
		private static final ExecutorFragment _Light__OclAny = new ExecutorFragment(Types._Light, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Light__OclElement = new ExecutorFragment(Types._Light, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _NotificationService__NotificationService = new ExecutorFragment(Types._NotificationService, ClassroomTables.Types._NotificationService);
		private static final ExecutorFragment _NotificationService__OclAny = new ExecutorFragment(Types._NotificationService, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _NotificationService__OclElement = new ExecutorFragment(Types._NotificationService, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _OperationalState__OclAny = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _OperationalState__OclElement = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _OperationalState__OclEnumeration = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _OperationalState__OclType = new ExecutorFragment(Types._OperationalState, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _OperationalState__OperationalState = new ExecutorFragment(Types._OperationalState, ClassroomTables.Types._OperationalState);

		private static final ExecutorFragment _Projector__Equipment = new ExecutorFragment(Types._Projector, ClassroomTables.Types._Equipment);
		private static final ExecutorFragment _Projector__OclAny = new ExecutorFragment(Types._Projector, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Projector__OclElement = new ExecutorFragment(Types._Projector, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Projector__Projector = new ExecutorFragment(Types._Projector, ClassroomTables.Types._Projector);

		private static final ExecutorFragment _Schedule__OclAny = new ExecutorFragment(Types._Schedule, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Schedule__OclElement = new ExecutorFragment(Types._Schedule, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Schedule__Schedule = new ExecutorFragment(Types._Schedule, ClassroomTables.Types._Schedule);

		private static final ExecutorFragment _Sensor__OclAny = new ExecutorFragment(Types._Sensor, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Sensor__OclElement = new ExecutorFragment(Types._Sensor, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Sensor__Sensor = new ExecutorFragment(Types._Sensor, ClassroomTables.Types._Sensor);

		private static final ExecutorFragment _SensorType__OclAny = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SensorType__OclElement = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SensorType__OclEnumeration = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _SensorType__OclType = new ExecutorFragment(Types._SensorType, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _SensorType__SensorType = new ExecutorFragment(Types._SensorType, ClassroomTables.Types._SensorType);

		private static final ExecutorFragment _Simulation__OclAny = new ExecutorFragment(Types._Simulation, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Simulation__OclElement = new ExecutorFragment(Types._Simulation, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Simulation__Simulation = new ExecutorFragment(Types._Simulation, ClassroomTables.Types._Simulation);

		private static final ExecutorFragment _SmartClassroomSystem__OclAny = new ExecutorFragment(Types._SmartClassroomSystem, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SmartClassroomSystem__OclElement = new ExecutorFragment(Types._SmartClassroomSystem, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SmartClassroomSystem__SmartClassroomSystem = new ExecutorFragment(Types._SmartClassroomSystem, ClassroomTables.Types._SmartClassroomSystem);

		private static final ExecutorFragment _StateVariable__OclAny = new ExecutorFragment(Types._StateVariable, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _StateVariable__OclElement = new ExecutorFragment(Types._StateVariable, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _StateVariable__OclEnumeration = new ExecutorFragment(Types._StateVariable, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _StateVariable__OclType = new ExecutorFragment(Types._StateVariable, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _StateVariable__StateVariable = new ExecutorFragment(Types._StateVariable, ClassroomTables.Types._StateVariable);

		private static final ExecutorFragment _TemporalCondition__Condition = new ExecutorFragment(Types._TemporalCondition, ClassroomTables.Types._Condition);
		private static final ExecutorFragment _TemporalCondition__OclAny = new ExecutorFragment(Types._TemporalCondition, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _TemporalCondition__OclElement = new ExecutorFragment(Types._TemporalCondition, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _TemporalCondition__TemporalCondition = new ExecutorFragment(Types._TemporalCondition, ClassroomTables.Types._TemporalCondition);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Action__message = new EcoreExecutorProperty(ClassroomPackage.Literals.ACTION__MESSAGE, Types._Action, 0);
		public static final ExecutorProperty _Action__targetEquipment = new EcoreExecutorProperty(ClassroomPackage.Literals.ACTION__TARGET_EQUIPMENT, Types._Action, 1);
		public static final ExecutorProperty _Action__targetMode = new EcoreExecutorProperty(ClassroomPackage.Literals.ACTION__TARGET_MODE, Types._Action, 2);
		public static final ExecutorProperty _Action__targetNotificationService = new EcoreExecutorProperty(ClassroomPackage.Literals.ACTION__TARGET_NOTIFICATION_SERVICE, Types._Action, 3);
		public static final ExecutorProperty _Action__type = new EcoreExecutorProperty(ClassroomPackage.Literals.ACTION__TYPE, Types._Action, 4);
		public static final ExecutorProperty _Action__AutomationRule__actions = new ExecutorPropertyWithImplementation("AutomationRule", Types._Action, 5, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__ACTIONS));

		public static final ExecutorProperty _AndCondition__left = new EcoreExecutorProperty(ClassroomPackage.Literals.AND_CONDITION__LEFT, Types._AndCondition, 0);
		public static final ExecutorProperty _AndCondition__right = new EcoreExecutorProperty(ClassroomPackage.Literals.AND_CONDITION__RIGHT, Types._AndCondition, 1);

		public static final ExecutorProperty _AutomationRule__actions = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__ACTIONS, Types._AutomationRule, 0);
		public static final ExecutorProperty _AutomationRule__classroom = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CLASSROOM, Types._AutomationRule, 1);
		public static final ExecutorProperty _AutomationRule__conditions = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CONDITIONS, Types._AutomationRule, 2);
		public static final ExecutorProperty _AutomationRule__name = new EcoreExecutorProperty(ClassroomPackage.Literals.AUTOMATION_RULE__NAME, Types._AutomationRule, 3);
		public static final ExecutorProperty _AutomationRule__SmartClassroomSystem__automationrules = new ExecutorPropertyWithImplementation("SmartClassroomSystem", Types._AutomationRule, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES));

		public static final ExecutorProperty _Classroom__capacity = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__CAPACITY, Types._Classroom, 0);
		public static final ExecutorProperty _Classroom__equipments = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__EQUIPMENTS, Types._Classroom, 1);
		public static final ExecutorProperty _Classroom__floor = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__FLOOR, Types._Classroom, 2);
		public static final ExecutorProperty _Classroom__id = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__ID, Types._Classroom, 3);
		public static final ExecutorProperty _Classroom__name = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__NAME, Types._Classroom, 4);
		public static final ExecutorProperty _Classroom__schedules = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__SCHEDULES, Types._Classroom, 5);
		public static final ExecutorProperty _Classroom__sensors = new EcoreExecutorProperty(ClassroomPackage.Literals.CLASSROOM__SENSORS, Types._Classroom, 6);
		public static final ExecutorProperty _Classroom__AutomationRule__classroom = new ExecutorPropertyWithImplementation("AutomationRule", Types._Classroom, 7, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CLASSROOM));
		public static final ExecutorProperty _Classroom__Simulation__classroom = new ExecutorPropertyWithImplementation("Simulation", Types._Classroom, 8, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SIMULATION__CLASSROOM));
		public static final ExecutorProperty _Classroom__SmartClassroomSystem__classrooms = new ExecutorPropertyWithImplementation("SmartClassroomSystem", Types._Classroom, 9, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__CLASSROOMS));

		public static final ExecutorProperty _ComparisonCondition__operator = new EcoreExecutorProperty(ClassroomPackage.Literals.COMPARISON_CONDITION__OPERATOR, Types._ComparisonCondition, 0);
		public static final ExecutorProperty _ComparisonCondition__value = new EcoreExecutorProperty(ClassroomPackage.Literals.COMPARISON_CONDITION__VALUE, Types._ComparisonCondition, 1);
		public static final ExecutorProperty _ComparisonCondition__variable = new EcoreExecutorProperty(ClassroomPackage.Literals.COMPARISON_CONDITION__VARIABLE, Types._ComparisonCondition, 2);

		public static final ExecutorProperty _Condition__AndCondition__left = new ExecutorPropertyWithImplementation("AndCondition", Types._Condition, 0, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AND_CONDITION__LEFT));
		public static final ExecutorProperty _Condition__AndCondition__right = new ExecutorPropertyWithImplementation("AndCondition", Types._Condition, 1, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AND_CONDITION__RIGHT));
		public static final ExecutorProperty _Condition__AutomationRule__conditions = new ExecutorPropertyWithImplementation("AutomationRule", Types._Condition, 2, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.AUTOMATION_RULE__CONDITIONS));
		public static final ExecutorProperty _Condition__TemporalCondition__condition = new ExecutorPropertyWithImplementation("TemporalCondition", Types._Condition, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.TEMPORAL_CONDITION__CONDITION));

		public static final ExecutorProperty _Course__code = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__CODE, Types._Course, 0);
		public static final ExecutorProperty _Course__name = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__NAME, Types._Course, 1);
		public static final ExecutorProperty _Course__registeredStudents = new EcoreExecutorProperty(ClassroomPackage.Literals.COURSE__REGISTERED_STUDENTS, Types._Course, 2);
		public static final ExecutorProperty _Course__Schedule__course = new ExecutorPropertyWithImplementation("Schedule", Types._Course, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SCHEDULE__COURSE));
		public static final ExecutorProperty _Course__SmartClassroomSystem__courses = new ExecutorPropertyWithImplementation("SmartClassroomSystem", Types._Course, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__COURSES));

		public static final ExecutorProperty _Equipment__id = new EcoreExecutorProperty(ClassroomPackage.Literals.EQUIPMENT__ID, Types._Equipment, 0);
		public static final ExecutorProperty _Equipment__state = new EcoreExecutorProperty(ClassroomPackage.Literals.EQUIPMENT__STATE, Types._Equipment, 1);
		public static final ExecutorProperty _Equipment__Action__targetEquipment = new ExecutorPropertyWithImplementation("Action", Types._Equipment, 2, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.ACTION__TARGET_EQUIPMENT));
		public static final ExecutorProperty _Equipment__Classroom__equipments = new ExecutorPropertyWithImplementation("Classroom", Types._Equipment, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CLASSROOM__EQUIPMENTS));

		public static final ExecutorProperty _HVAC__mode = new EcoreExecutorProperty(ClassroomPackage.Literals.HVAC__MODE, Types._HVAC, 0);

		public static final ExecutorProperty _NotificationService__name = new EcoreExecutorProperty(ClassroomPackage.Literals.NOTIFICATION_SERVICE__NAME, Types._NotificationService, 0);
		public static final ExecutorProperty _NotificationService__Action__targetNotificationService = new ExecutorPropertyWithImplementation("Action", Types._NotificationService, 1, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.ACTION__TARGET_NOTIFICATION_SERVICE));
		public static final ExecutorProperty _NotificationService__SmartClassroomSystem__notificationService = new ExecutorPropertyWithImplementation("SmartClassroomSystem", Types._NotificationService, 2, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE));

		public static final ExecutorProperty _Schedule__course = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE__COURSE, Types._Schedule, 0);
		public static final ExecutorProperty _Schedule__day = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE__DAY, Types._Schedule, 1);
		public static final ExecutorProperty _Schedule__endTime = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE__END_TIME, Types._Schedule, 2);
		public static final ExecutorProperty _Schedule__startTime = new EcoreExecutorProperty(ClassroomPackage.Literals.SCHEDULE__START_TIME, Types._Schedule, 3);
		public static final ExecutorProperty _Schedule__Classroom__schedules = new ExecutorPropertyWithImplementation("Classroom", Types._Schedule, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CLASSROOM__SCHEDULES));

		public static final ExecutorProperty _Sensor__id = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__ID, Types._Sensor, 0);
		public static final ExecutorProperty _Sensor__measurementInterval = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__MEASUREMENT_INTERVAL, Types._Sensor, 1);
		public static final ExecutorProperty _Sensor__type = new EcoreExecutorProperty(ClassroomPackage.Literals.SENSOR__TYPE, Types._Sensor, 2);
		public static final ExecutorProperty _Sensor__Classroom__sensors = new ExecutorPropertyWithImplementation("Classroom", Types._Sensor, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.CLASSROOM__SENSORS));

		public static final ExecutorProperty _Simulation__classroom = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__CLASSROOM, Types._Simulation, 0);
		public static final ExecutorProperty _Simulation__duration = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__DURATION, Types._Simulation, 1);
		public static final ExecutorProperty _Simulation__startTime = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__START_TIME, Types._Simulation, 2);
		public static final ExecutorProperty _Simulation__timeInterval = new EcoreExecutorProperty(ClassroomPackage.Literals.SIMULATION__TIME_INTERVAL, Types._Simulation, 3);
		public static final ExecutorProperty _Simulation__SmartClassroomSystem__simulation = new ExecutorPropertyWithImplementation("SmartClassroomSystem", Types._Simulation, 4, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__SIMULATION));

		public static final ExecutorProperty _SmartClassroomSystem__automationrules = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES, Types._SmartClassroomSystem, 0);
		public static final ExecutorProperty _SmartClassroomSystem__classrooms = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__CLASSROOMS, Types._SmartClassroomSystem, 1);
		public static final ExecutorProperty _SmartClassroomSystem__courses = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__COURSES, Types._SmartClassroomSystem, 2);
		public static final ExecutorProperty _SmartClassroomSystem__name = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NAME, Types._SmartClassroomSystem, 3);
		public static final ExecutorProperty _SmartClassroomSystem__notificationService = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE, Types._SmartClassroomSystem, 4);
		public static final ExecutorProperty _SmartClassroomSystem__simulation = new EcoreExecutorProperty(ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM__SIMULATION, Types._SmartClassroomSystem, 5);

		public static final ExecutorProperty _TemporalCondition__condition = new EcoreExecutorProperty(ClassroomPackage.Literals.TEMPORAL_CONDITION__CONDITION, Types._TemporalCondition, 0);
		public static final ExecutorProperty _TemporalCondition__durationMinutes = new EcoreExecutorProperty(ClassroomPackage.Literals.TEMPORAL_CONDITION__DURATION_MINUTES, Types._TemporalCondition, 1);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Action =
			{
				Fragments._Action__OclAny /* 0 */,
				Fragments._Action__OclElement /* 1 */,
				Fragments._Action__Action /* 2 */
			};
		private static final int /*@NonNull*/ [] __Action = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ActionType =
			{
				Fragments._ActionType__OclAny /* 0 */,
				Fragments._ActionType__OclElement /* 1 */,
				Fragments._ActionType__OclType /* 2 */,
				Fragments._ActionType__OclEnumeration /* 3 */,
				Fragments._ActionType__ActionType /* 4 */
			};
		private static final int /*@NonNull*/ [] __ActionType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _AndCondition =
			{
				Fragments._AndCondition__OclAny /* 0 */,
				Fragments._AndCondition__OclElement /* 1 */,
				Fragments._AndCondition__Condition /* 2 */,
				Fragments._AndCondition__AndCondition /* 3 */
			};
		private static final int /*@NonNull*/ [] __AndCondition = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _AutomationRule =
			{
				Fragments._AutomationRule__OclAny /* 0 */,
				Fragments._AutomationRule__OclElement /* 1 */,
				Fragments._AutomationRule__AutomationRule /* 2 */
			};
		private static final int /*@NonNull*/ [] __AutomationRule = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Classroom =
			{
				Fragments._Classroom__OclAny /* 0 */,
				Fragments._Classroom__OclElement /* 1 */,
				Fragments._Classroom__Classroom /* 2 */
			};
		private static final int /*@NonNull*/ [] __Classroom = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ComparisonCondition =
			{
				Fragments._ComparisonCondition__OclAny /* 0 */,
				Fragments._ComparisonCondition__OclElement /* 1 */,
				Fragments._ComparisonCondition__Condition /* 2 */,
				Fragments._ComparisonCondition__ComparisonCondition /* 3 */
			};
		private static final int /*@NonNull*/ [] __ComparisonCondition = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ComparisonOperator =
			{
				Fragments._ComparisonOperator__OclAny /* 0 */,
				Fragments._ComparisonOperator__OclElement /* 1 */,
				Fragments._ComparisonOperator__OclType /* 2 */,
				Fragments._ComparisonOperator__OclEnumeration /* 3 */,
				Fragments._ComparisonOperator__ComparisonOperator /* 4 */
			};
		private static final int /*@NonNull*/ [] __ComparisonOperator = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Condition =
			{
				Fragments._Condition__OclAny /* 0 */,
				Fragments._Condition__OclElement /* 1 */,
				Fragments._Condition__Condition /* 2 */
			};
		private static final int /*@NonNull*/ [] __Condition = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Course =
			{
				Fragments._Course__OclAny /* 0 */,
				Fragments._Course__OclElement /* 1 */,
				Fragments._Course__Course /* 2 */
			};
		private static final int /*@NonNull*/ [] __Course = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _DayOfWeek =
			{
				Fragments._DayOfWeek__OclAny /* 0 */,
				Fragments._DayOfWeek__OclElement /* 1 */,
				Fragments._DayOfWeek__OclType /* 2 */,
				Fragments._DayOfWeek__OclEnumeration /* 3 */,
				Fragments._DayOfWeek__DayOfWeek /* 4 */
			};
		private static final int /*@NonNull*/ [] __DayOfWeek = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Equipment =
			{
				Fragments._Equipment__OclAny /* 0 */,
				Fragments._Equipment__OclElement /* 1 */,
				Fragments._Equipment__Equipment /* 2 */
			};
		private static final int /*@NonNull*/ [] __Equipment = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _HVAC =
			{
				Fragments._HVAC__OclAny /* 0 */,
				Fragments._HVAC__OclElement /* 1 */,
				Fragments._HVAC__Equipment /* 2 */,
				Fragments._HVAC__HVAC /* 3 */
			};
		private static final int /*@NonNull*/ [] __HVAC = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _HVACMode =
			{
				Fragments._HVACMode__OclAny /* 0 */,
				Fragments._HVACMode__OclElement /* 1 */,
				Fragments._HVACMode__OclType /* 2 */,
				Fragments._HVACMode__OclEnumeration /* 3 */,
				Fragments._HVACMode__HVACMode /* 4 */
			};
		private static final int /*@NonNull*/ [] __HVACMode = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Light =
			{
				Fragments._Light__OclAny /* 0 */,
				Fragments._Light__OclElement /* 1 */,
				Fragments._Light__Equipment /* 2 */,
				Fragments._Light__Light /* 3 */
			};
		private static final int /*@NonNull*/ [] __Light = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _NotificationService =
			{
				Fragments._NotificationService__OclAny /* 0 */,
				Fragments._NotificationService__OclElement /* 1 */,
				Fragments._NotificationService__NotificationService /* 2 */
			};
		private static final int /*@NonNull*/ [] __NotificationService = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _OperationalState =
			{
				Fragments._OperationalState__OclAny /* 0 */,
				Fragments._OperationalState__OclElement /* 1 */,
				Fragments._OperationalState__OclType /* 2 */,
				Fragments._OperationalState__OclEnumeration /* 3 */,
				Fragments._OperationalState__OperationalState /* 4 */
			};
		private static final int /*@NonNull*/ [] __OperationalState = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Projector =
			{
				Fragments._Projector__OclAny /* 0 */,
				Fragments._Projector__OclElement /* 1 */,
				Fragments._Projector__Equipment /* 2 */,
				Fragments._Projector__Projector /* 3 */
			};
		private static final int /*@NonNull*/ [] __Projector = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Schedule =
			{
				Fragments._Schedule__OclAny /* 0 */,
				Fragments._Schedule__OclElement /* 1 */,
				Fragments._Schedule__Schedule /* 2 */
			};
		private static final int /*@NonNull*/ [] __Schedule = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Sensor =
			{
				Fragments._Sensor__OclAny /* 0 */,
				Fragments._Sensor__OclElement /* 1 */,
				Fragments._Sensor__Sensor /* 2 */
			};
		private static final int /*@NonNull*/ [] __Sensor = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SensorType =
			{
				Fragments._SensorType__OclAny /* 0 */,
				Fragments._SensorType__OclElement /* 1 */,
				Fragments._SensorType__OclType /* 2 */,
				Fragments._SensorType__OclEnumeration /* 3 */,
				Fragments._SensorType__SensorType /* 4 */
			};
		private static final int /*@NonNull*/ [] __SensorType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Simulation =
			{
				Fragments._Simulation__OclAny /* 0 */,
				Fragments._Simulation__OclElement /* 1 */,
				Fragments._Simulation__Simulation /* 2 */
			};
		private static final int /*@NonNull*/ [] __Simulation = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SmartClassroomSystem =
			{
				Fragments._SmartClassroomSystem__OclAny /* 0 */,
				Fragments._SmartClassroomSystem__OclElement /* 1 */,
				Fragments._SmartClassroomSystem__SmartClassroomSystem /* 2 */
			};
		private static final int /*@NonNull*/ [] __SmartClassroomSystem = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _StateVariable =
			{
				Fragments._StateVariable__OclAny /* 0 */,
				Fragments._StateVariable__OclElement /* 1 */,
				Fragments._StateVariable__OclType /* 2 */,
				Fragments._StateVariable__OclEnumeration /* 3 */,
				Fragments._StateVariable__StateVariable /* 4 */
			};
		private static final int /*@NonNull*/ [] __StateVariable = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _TemporalCondition =
			{
				Fragments._TemporalCondition__OclAny /* 0 */,
				Fragments._TemporalCondition__OclElement /* 1 */,
				Fragments._TemporalCondition__Condition /* 2 */,
				Fragments._TemporalCondition__TemporalCondition /* 3 */
			};
		private static final int /*@NonNull*/ [] __TemporalCondition = { 1,1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Action.initFragments(_Action, __Action);
			Types._ActionType.initFragments(_ActionType, __ActionType);
			Types._AndCondition.initFragments(_AndCondition, __AndCondition);
			Types._AutomationRule.initFragments(_AutomationRule, __AutomationRule);
			Types._Classroom.initFragments(_Classroom, __Classroom);
			Types._ComparisonCondition.initFragments(_ComparisonCondition, __ComparisonCondition);
			Types._ComparisonOperator.initFragments(_ComparisonOperator, __ComparisonOperator);
			Types._Condition.initFragments(_Condition, __Condition);
			Types._Course.initFragments(_Course, __Course);
			Types._DayOfWeek.initFragments(_DayOfWeek, __DayOfWeek);
			Types._Equipment.initFragments(_Equipment, __Equipment);
			Types._HVAC.initFragments(_HVAC, __HVAC);
			Types._HVACMode.initFragments(_HVACMode, __HVACMode);
			Types._Light.initFragments(_Light, __Light);
			Types._NotificationService.initFragments(_NotificationService, __NotificationService);
			Types._OperationalState.initFragments(_OperationalState, __OperationalState);
			Types._Projector.initFragments(_Projector, __Projector);
			Types._Schedule.initFragments(_Schedule, __Schedule);
			Types._Sensor.initFragments(_Sensor, __Sensor);
			Types._SensorType.initFragments(_SensorType, __SensorType);
			Types._Simulation.initFragments(_Simulation, __Simulation);
			Types._SmartClassroomSystem.initFragments(_SmartClassroomSystem, __SmartClassroomSystem);
			Types._StateVariable.initFragments(_StateVariable, __StateVariable);
			Types._TemporalCondition.initFragments(_TemporalCondition, __TemporalCondition);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Action__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ActionType__ActionType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _AndCondition__AndCondition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AndCondition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AndCondition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _AndCondition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__AutomationRule = {};
		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _AutomationRule__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__Classroom = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Classroom__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonCondition__ComparisonCondition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonCondition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonCondition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonCondition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOperator__ComparisonOperator = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOperator__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOperator__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOperator__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ComparisonOperator__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Condition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Condition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Course__Course = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Course__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Course__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__DayOfWeek = {};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _DayOfWeek__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Equipment__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__HVAC = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HVAC__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _HVACMode__HVACMode = {};
		private static final ExecutorOperation /*@NonNull*/ [] _HVACMode__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HVACMode__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HVACMode__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _HVACMode__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Light__Light = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Light__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _NotificationService__NotificationService = {};
		private static final ExecutorOperation /*@NonNull*/ [] _NotificationService__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _NotificationService__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OperationalState = {};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OperationalState__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Projector__Projector = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__Equipment = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Projector__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Schedule__Schedule = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Schedule__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Schedule__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__Sensor = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Sensor__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__SensorType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SensorType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__Simulation = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Simulation__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SmartClassroomSystem__SmartClassroomSystem = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SmartClassroomSystem__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SmartClassroomSystem__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _StateVariable__StateVariable = {};
		private static final ExecutorOperation /*@NonNull*/ [] _StateVariable__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _StateVariable__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _StateVariable__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _StateVariable__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _TemporalCondition__TemporalCondition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _TemporalCondition__Condition = {};
		private static final ExecutorOperation /*@NonNull*/ [] _TemporalCondition__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _TemporalCondition__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initOperations(_Action__Action);
			Fragments._Action__OclAny.initOperations(_Action__OclAny);
			Fragments._Action__OclElement.initOperations(_Action__OclElement);

			Fragments._ActionType__ActionType.initOperations(_ActionType__ActionType);
			Fragments._ActionType__OclAny.initOperations(_ActionType__OclAny);
			Fragments._ActionType__OclElement.initOperations(_ActionType__OclElement);
			Fragments._ActionType__OclEnumeration.initOperations(_ActionType__OclEnumeration);
			Fragments._ActionType__OclType.initOperations(_ActionType__OclType);

			Fragments._AndCondition__AndCondition.initOperations(_AndCondition__AndCondition);
			Fragments._AndCondition__Condition.initOperations(_AndCondition__Condition);
			Fragments._AndCondition__OclAny.initOperations(_AndCondition__OclAny);
			Fragments._AndCondition__OclElement.initOperations(_AndCondition__OclElement);

			Fragments._AutomationRule__AutomationRule.initOperations(_AutomationRule__AutomationRule);
			Fragments._AutomationRule__OclAny.initOperations(_AutomationRule__OclAny);
			Fragments._AutomationRule__OclElement.initOperations(_AutomationRule__OclElement);

			Fragments._Classroom__Classroom.initOperations(_Classroom__Classroom);
			Fragments._Classroom__OclAny.initOperations(_Classroom__OclAny);
			Fragments._Classroom__OclElement.initOperations(_Classroom__OclElement);

			Fragments._ComparisonCondition__ComparisonCondition.initOperations(_ComparisonCondition__ComparisonCondition);
			Fragments._ComparisonCondition__Condition.initOperations(_ComparisonCondition__Condition);
			Fragments._ComparisonCondition__OclAny.initOperations(_ComparisonCondition__OclAny);
			Fragments._ComparisonCondition__OclElement.initOperations(_ComparisonCondition__OclElement);

			Fragments._ComparisonOperator__ComparisonOperator.initOperations(_ComparisonOperator__ComparisonOperator);
			Fragments._ComparisonOperator__OclAny.initOperations(_ComparisonOperator__OclAny);
			Fragments._ComparisonOperator__OclElement.initOperations(_ComparisonOperator__OclElement);
			Fragments._ComparisonOperator__OclEnumeration.initOperations(_ComparisonOperator__OclEnumeration);
			Fragments._ComparisonOperator__OclType.initOperations(_ComparisonOperator__OclType);

			Fragments._Condition__Condition.initOperations(_Condition__Condition);
			Fragments._Condition__OclAny.initOperations(_Condition__OclAny);
			Fragments._Condition__OclElement.initOperations(_Condition__OclElement);

			Fragments._Course__Course.initOperations(_Course__Course);
			Fragments._Course__OclAny.initOperations(_Course__OclAny);
			Fragments._Course__OclElement.initOperations(_Course__OclElement);

			Fragments._DayOfWeek__DayOfWeek.initOperations(_DayOfWeek__DayOfWeek);
			Fragments._DayOfWeek__OclAny.initOperations(_DayOfWeek__OclAny);
			Fragments._DayOfWeek__OclElement.initOperations(_DayOfWeek__OclElement);
			Fragments._DayOfWeek__OclEnumeration.initOperations(_DayOfWeek__OclEnumeration);
			Fragments._DayOfWeek__OclType.initOperations(_DayOfWeek__OclType);

			Fragments._Equipment__Equipment.initOperations(_Equipment__Equipment);
			Fragments._Equipment__OclAny.initOperations(_Equipment__OclAny);
			Fragments._Equipment__OclElement.initOperations(_Equipment__OclElement);

			Fragments._HVAC__Equipment.initOperations(_HVAC__Equipment);
			Fragments._HVAC__HVAC.initOperations(_HVAC__HVAC);
			Fragments._HVAC__OclAny.initOperations(_HVAC__OclAny);
			Fragments._HVAC__OclElement.initOperations(_HVAC__OclElement);

			Fragments._HVACMode__HVACMode.initOperations(_HVACMode__HVACMode);
			Fragments._HVACMode__OclAny.initOperations(_HVACMode__OclAny);
			Fragments._HVACMode__OclElement.initOperations(_HVACMode__OclElement);
			Fragments._HVACMode__OclEnumeration.initOperations(_HVACMode__OclEnumeration);
			Fragments._HVACMode__OclType.initOperations(_HVACMode__OclType);

			Fragments._Light__Equipment.initOperations(_Light__Equipment);
			Fragments._Light__Light.initOperations(_Light__Light);
			Fragments._Light__OclAny.initOperations(_Light__OclAny);
			Fragments._Light__OclElement.initOperations(_Light__OclElement);

			Fragments._NotificationService__NotificationService.initOperations(_NotificationService__NotificationService);
			Fragments._NotificationService__OclAny.initOperations(_NotificationService__OclAny);
			Fragments._NotificationService__OclElement.initOperations(_NotificationService__OclElement);

			Fragments._OperationalState__OclAny.initOperations(_OperationalState__OclAny);
			Fragments._OperationalState__OclElement.initOperations(_OperationalState__OclElement);
			Fragments._OperationalState__OclEnumeration.initOperations(_OperationalState__OclEnumeration);
			Fragments._OperationalState__OclType.initOperations(_OperationalState__OclType);
			Fragments._OperationalState__OperationalState.initOperations(_OperationalState__OperationalState);

			Fragments._Projector__Equipment.initOperations(_Projector__Equipment);
			Fragments._Projector__OclAny.initOperations(_Projector__OclAny);
			Fragments._Projector__OclElement.initOperations(_Projector__OclElement);
			Fragments._Projector__Projector.initOperations(_Projector__Projector);

			Fragments._Schedule__OclAny.initOperations(_Schedule__OclAny);
			Fragments._Schedule__OclElement.initOperations(_Schedule__OclElement);
			Fragments._Schedule__Schedule.initOperations(_Schedule__Schedule);

			Fragments._Sensor__OclAny.initOperations(_Sensor__OclAny);
			Fragments._Sensor__OclElement.initOperations(_Sensor__OclElement);
			Fragments._Sensor__Sensor.initOperations(_Sensor__Sensor);

			Fragments._SensorType__OclAny.initOperations(_SensorType__OclAny);
			Fragments._SensorType__OclElement.initOperations(_SensorType__OclElement);
			Fragments._SensorType__OclEnumeration.initOperations(_SensorType__OclEnumeration);
			Fragments._SensorType__OclType.initOperations(_SensorType__OclType);
			Fragments._SensorType__SensorType.initOperations(_SensorType__SensorType);

			Fragments._Simulation__OclAny.initOperations(_Simulation__OclAny);
			Fragments._Simulation__OclElement.initOperations(_Simulation__OclElement);
			Fragments._Simulation__Simulation.initOperations(_Simulation__Simulation);

			Fragments._SmartClassroomSystem__OclAny.initOperations(_SmartClassroomSystem__OclAny);
			Fragments._SmartClassroomSystem__OclElement.initOperations(_SmartClassroomSystem__OclElement);
			Fragments._SmartClassroomSystem__SmartClassroomSystem.initOperations(_SmartClassroomSystem__SmartClassroomSystem);

			Fragments._StateVariable__OclAny.initOperations(_StateVariable__OclAny);
			Fragments._StateVariable__OclElement.initOperations(_StateVariable__OclElement);
			Fragments._StateVariable__OclEnumeration.initOperations(_StateVariable__OclEnumeration);
			Fragments._StateVariable__OclType.initOperations(_StateVariable__OclType);
			Fragments._StateVariable__StateVariable.initOperations(_StateVariable__StateVariable);

			Fragments._TemporalCondition__Condition.initOperations(_TemporalCondition__Condition);
			Fragments._TemporalCondition__OclAny.initOperations(_TemporalCondition__OclAny);
			Fragments._TemporalCondition__OclElement.initOperations(_TemporalCondition__OclElement);
			Fragments._TemporalCondition__TemporalCondition.initOperations(_TemporalCondition__TemporalCondition);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Action = {
			ClassroomTables.Properties._Action__message,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Action__targetEquipment,
			ClassroomTables.Properties._Action__targetMode,
			ClassroomTables.Properties._Action__targetNotificationService,
			ClassroomTables.Properties._Action__type
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ActionType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _AndCondition = {
			ClassroomTables.Properties._AndCondition__left,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._AndCondition__right
		};

		private static final ExecutorProperty /*@NonNull*/ [] _AutomationRule = {
			ClassroomTables.Properties._AutomationRule__actions,
			ClassroomTables.Properties._AutomationRule__classroom,
			ClassroomTables.Properties._AutomationRule__conditions,
			ClassroomTables.Properties._AutomationRule__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Classroom = {
			ClassroomTables.Properties._Classroom__capacity,
			ClassroomTables.Properties._Classroom__equipments,
			ClassroomTables.Properties._Classroom__floor,
			ClassroomTables.Properties._Classroom__id,
			ClassroomTables.Properties._Classroom__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Classroom__schedules,
			ClassroomTables.Properties._Classroom__sensors
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ComparisonCondition = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._ComparisonCondition__operator,
			ClassroomTables.Properties._ComparisonCondition__value,
			ClassroomTables.Properties._ComparisonCondition__variable
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ComparisonOperator = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Condition = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Course = {
			ClassroomTables.Properties._Course__code,
			ClassroomTables.Properties._Course__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Course__registeredStudents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _DayOfWeek = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Equipment = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _HVAC = {
			ClassroomTables.Properties._Equipment__id,
			ClassroomTables.Properties._HVAC__mode,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _HVACMode = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Light = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _NotificationService = {
			ClassroomTables.Properties._NotificationService__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _OperationalState = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Projector = {
			ClassroomTables.Properties._Equipment__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Equipment__state
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Schedule = {
			ClassroomTables.Properties._Schedule__course,
			ClassroomTables.Properties._Schedule__day,
			ClassroomTables.Properties._Schedule__endTime,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Schedule__startTime
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Sensor = {
			ClassroomTables.Properties._Sensor__id,
			ClassroomTables.Properties._Sensor__measurementInterval,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Sensor__type
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SensorType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Simulation = {
			ClassroomTables.Properties._Simulation__classroom,
			ClassroomTables.Properties._Simulation__duration,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Simulation__startTime,
			ClassroomTables.Properties._Simulation__timeInterval
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SmartClassroomSystem = {
			ClassroomTables.Properties._SmartClassroomSystem__automationrules,
			ClassroomTables.Properties._SmartClassroomSystem__classrooms,
			ClassroomTables.Properties._SmartClassroomSystem__courses,
			ClassroomTables.Properties._SmartClassroomSystem__name,
			ClassroomTables.Properties._SmartClassroomSystem__notificationService,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._SmartClassroomSystem__simulation
		};

		private static final ExecutorProperty /*@NonNull*/ [] _StateVariable = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _TemporalCondition = {
			ClassroomTables.Properties._TemporalCondition__condition,
			ClassroomTables.Properties._TemporalCondition__durationMinutes,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initProperties(_Action);
			Fragments._ActionType__ActionType.initProperties(_ActionType);
			Fragments._AndCondition__AndCondition.initProperties(_AndCondition);
			Fragments._AutomationRule__AutomationRule.initProperties(_AutomationRule);
			Fragments._Classroom__Classroom.initProperties(_Classroom);
			Fragments._ComparisonCondition__ComparisonCondition.initProperties(_ComparisonCondition);
			Fragments._ComparisonOperator__ComparisonOperator.initProperties(_ComparisonOperator);
			Fragments._Condition__Condition.initProperties(_Condition);
			Fragments._Course__Course.initProperties(_Course);
			Fragments._DayOfWeek__DayOfWeek.initProperties(_DayOfWeek);
			Fragments._Equipment__Equipment.initProperties(_Equipment);
			Fragments._HVAC__HVAC.initProperties(_HVAC);
			Fragments._HVACMode__HVACMode.initProperties(_HVACMode);
			Fragments._Light__Light.initProperties(_Light);
			Fragments._NotificationService__NotificationService.initProperties(_NotificationService);
			Fragments._OperationalState__OperationalState.initProperties(_OperationalState);
			Fragments._Projector__Projector.initProperties(_Projector);
			Fragments._Schedule__Schedule.initProperties(_Schedule);
			Fragments._Sensor__Sensor.initProperties(_Sensor);
			Fragments._SensorType__SensorType.initProperties(_SensorType);
			Fragments._Simulation__Simulation.initProperties(_Simulation);
			Fragments._SmartClassroomSystem__SmartClassroomSystem.initProperties(_SmartClassroomSystem);
			Fragments._StateVariable__StateVariable.initProperties(_StateVariable);
			Fragments._TemporalCondition__TemporalCondition.initProperties(_TemporalCondition);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _ActionType__TURN_ON = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.ACTION_TYPE.getEEnumLiteral("TURN_ON"), Types._ActionType, 0);
		public static final EcoreExecutorEnumerationLiteral _ActionType__TURN_OFF = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.ACTION_TYPE.getEEnumLiteral("TURN_OFF"), Types._ActionType, 1);
		public static final EcoreExecutorEnumerationLiteral _ActionType__SET_MODE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.ACTION_TYPE.getEEnumLiteral("SET_MODE"), Types._ActionType, 2);
		public static final EcoreExecutorEnumerationLiteral _ActionType__NOTIFY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.ACTION_TYPE.getEEnumLiteral("NOTIFY"), Types._ActionType, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _ActionType = {
			_ActionType__TURN_ON,
			_ActionType__TURN_OFF,
			_ActionType__SET_MODE,
			_ActionType__NOTIFY
		};

		public static final EcoreExecutorEnumerationLiteral _ComparisonOperator__EQUAL = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OPERATOR.getEEnumLiteral("EQUAL"), Types._ComparisonOperator, 0);
		public static final EcoreExecutorEnumerationLiteral _ComparisonOperator__GREATER_THAN = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OPERATOR.getEEnumLiteral("GREATER_THAN"), Types._ComparisonOperator, 1);
		public static final EcoreExecutorEnumerationLiteral _ComparisonOperator__LESS_THAN = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.COMPARISON_OPERATOR.getEEnumLiteral("LESS_THAN"), Types._ComparisonOperator, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _ComparisonOperator = {
			_ComparisonOperator__EQUAL,
			_ComparisonOperator__GREATER_THAN,
			_ComparisonOperator__LESS_THAN
		};

		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__MONDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("MONDAY"), Types._DayOfWeek, 0);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__TUESDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("TUESDAY"), Types._DayOfWeek, 1);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__WEDNESDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("WEDNESDAY"), Types._DayOfWeek, 2);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__THURSDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("THURSDAY"), Types._DayOfWeek, 3);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__FRIDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("FRIDAY"), Types._DayOfWeek, 4);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__SATURDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("SATURDAY"), Types._DayOfWeek, 5);
		public static final EcoreExecutorEnumerationLiteral _DayOfWeek__SUNDAY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.DAY_OF_WEEK.getEEnumLiteral("SUNDAY"), Types._DayOfWeek, 6);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _DayOfWeek = {
			_DayOfWeek__MONDAY,
			_DayOfWeek__TUESDAY,
			_DayOfWeek__WEDNESDAY,
			_DayOfWeek__THURSDAY,
			_DayOfWeek__FRIDAY,
			_DayOfWeek__SATURDAY,
			_DayOfWeek__SUNDAY
		};

		public static final EcoreExecutorEnumerationLiteral _HVACMode__OFF = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("OFF"), Types._HVACMode, 0);
		public static final EcoreExecutorEnumerationLiteral _HVACMode__HEATING = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("HEATING"), Types._HVACMode, 1);
		public static final EcoreExecutorEnumerationLiteral _HVACMode__COOLING = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("COOLING"), Types._HVACMode, 2);
		public static final EcoreExecutorEnumerationLiteral _HVACMode__AUTOMATIC = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.HVAC_MODE.getEEnumLiteral("AUTOMATIC"), Types._HVACMode, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _HVACMode = {
			_HVACMode__OFF,
			_HVACMode__HEATING,
			_HVACMode__COOLING,
			_HVACMode__AUTOMATIC
		};

		public static final EcoreExecutorEnumerationLiteral _OperationalState__INACTIVE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.OPERATIONAL_STATE.getEEnumLiteral("INACTIVE"), Types._OperationalState, 0);
		public static final EcoreExecutorEnumerationLiteral _OperationalState__ACTIVE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.OPERATIONAL_STATE.getEEnumLiteral("ACTIVE"), Types._OperationalState, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _OperationalState = {
			_OperationalState__INACTIVE,
			_OperationalState__ACTIVE
		};

		public static final EcoreExecutorEnumerationLiteral _SensorType__OCCUPANCY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("OCCUPANCY"), Types._SensorType, 0);
		public static final EcoreExecutorEnumerationLiteral _SensorType__TEMPERATURE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("TEMPERATURE"), Types._SensorType, 1);
		public static final EcoreExecutorEnumerationLiteral _SensorType__ILLUMINANCE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SENSOR_TYPE.getEEnumLiteral("ILLUMINANCE"), Types._SensorType, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _SensorType = {
			_SensorType__OCCUPANCY,
			_SensorType__TEMPERATURE,
			_SensorType__ILLUMINANCE
		};

		public static final EcoreExecutorEnumerationLiteral _StateVariable__OCCUPANCY = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.STATE_VARIABLE.getEEnumLiteral("OCCUPANCY"), Types._StateVariable, 0);
		public static final EcoreExecutorEnumerationLiteral _StateVariable__TEMPERATURE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.STATE_VARIABLE.getEEnumLiteral("TEMPERATURE"), Types._StateVariable, 1);
		public static final EcoreExecutorEnumerationLiteral _StateVariable__ILLUMINANCE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.STATE_VARIABLE.getEEnumLiteral("ILLUMINANCE"), Types._StateVariable, 2);
		public static final EcoreExecutorEnumerationLiteral _StateVariable__OCCUPANCY_PERCENTAGE = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.STATE_VARIABLE.getEEnumLiteral("OCCUPANCY_PERCENTAGE"), Types._StateVariable, 3);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _StateVariable = {
			_StateVariable__OCCUPANCY,
			_StateVariable__TEMPERATURE,
			_StateVariable__ILLUMINANCE,
			_StateVariable__OCCUPANCY_PERCENTAGE
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._ActionType.initLiterals(_ActionType);
			Types._ComparisonOperator.initLiterals(_ComparisonOperator);
			Types._DayOfWeek.initLiterals(_DayOfWeek);
			Types._HVACMode.initLiterals(_HVACMode);
			Types._OperationalState.initLiterals(_OperationalState);
			Types._SensorType.initLiterals(_SensorType);
			Types._StateVariable.initLiterals(_StateVariable);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new ClassroomTables();
	}

	private ClassroomTables() {
		super(ClassroomPackage.eNS_URI);
	}
}
