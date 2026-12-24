/**
 */
package cmp453.group12.classroom.impl;

import cmp453.group12.classroom.Classroom;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.ClassroomTables;
import cmp453.group12.classroom.Course;
import cmp453.group12.classroom.DayOfWeek;
import cmp453.group12.classroom.Equipment;
import cmp453.group12.classroom.Schedule;
import cmp453.group12.classroom.Sensor;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.StandardLibrary;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.internal.library.executor.ExecutorMultipleIterationManager;

import org.eclipse.ocl.pivot.library.AbstractSimpleOperation;

import org.eclipse.ocl.pivot.library.LibraryIteration.LibraryIterationExtension;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Classroom</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getCapacity <em>Capacity</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getFloor <em>Floor</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getSchedules <em>Schedules</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getEquipments <em>Equipments</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ClassroomImpl#getSensors <em>Sensors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ClassroomImpl extends MinimalEObjectImpl.Container implements Classroom {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getCapacity() <em>Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacity()
	 * @generated
	 * @ordered
	 */
	protected static final int CAPACITY_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getCapacity() <em>Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCapacity()
	 * @generated
	 * @ordered
	 */
	protected int capacity = CAPACITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getFloor() <em>Floor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFloor()
	 * @generated
	 * @ordered
	 */
	protected static final int FLOOR_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getFloor() <em>Floor</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFloor()
	 * @generated
	 * @ordered
	 */
	protected int floor = FLOOR_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSchedules() <em>Schedules</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSchedules()
	 * @generated
	 * @ordered
	 */
	protected EList<Schedule> schedules;

	/**
	 * The cached value of the '{@link #getEquipments() <em>Equipments</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEquipments()
	 * @generated
	 * @ordered
	 */
	protected EList<Equipment> equipments;

	/**
	 * The cached value of the '{@link #getSensors() <em>Sensors</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSensors()
	 * @generated
	 * @ordered
	 */
	protected EList<Sensor> sensors;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ClassroomImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.CLASSROOM;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getCapacity() {
		return capacity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCapacity(int newCapacity) {
		int oldCapacity = capacity;
		capacity = newCapacity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__CAPACITY, oldCapacity,
					capacity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getFloor() {
		return floor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFloor(int newFloor) {
		int oldFloor = floor;
		floor = newFloor;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.CLASSROOM__FLOOR, oldFloor, floor));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Schedule> getSchedules() {
		if (schedules == null) {
			schedules = new EObjectContainmentEList<Schedule>(Schedule.class, this,
					ClassroomPackage.CLASSROOM__SCHEDULES);
		}
		return schedules;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Equipment> getEquipments() {
		if (equipments == null) {
			equipments = new EObjectContainmentEList<Equipment>(Equipment.class, this,
					ClassroomPackage.CLASSROOM__EQUIPMENTS);
		}
		return equipments;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Sensor> getSensors() {
		if (sensors == null) {
			sensors = new EObjectContainmentEList<Sensor>(Sensor.class, this, ClassroomPackage.CLASSROOM__SENSORS);
		}
		return sensors;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC04_UniqueSensorId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC04_UniqueSensorId";
		try {
			/**
			 *
			 * inv DC04_UniqueSensorId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = sensors->isUnique(s | s.id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Sensor> sensors = this.getSensors();
				final /*@NonInvalid*/ OrderedSetValue BOXED_sensors = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Sensor, sensors);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Sensor);
				Iterator<Object> ITERATOR_s = BOXED_sensors.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR_s.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Sensor s = (Sensor) ITERATOR_s.next();
					/**
					 * s.id
					 */
					final /*@NonInvalid*/ String id = s.getId();
					//
					if (accumulator.includes(id) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(id);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC03_UniqueEquipmentId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC03_UniqueEquipmentId";
		try {
			/**
			 *
			 * inv DC03_UniqueEquipmentId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = equipments->isUnique(e | e.id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Equipment> equipments = this.getEquipments();
				final /*@NonInvalid*/ OrderedSetValue BOXED_equipments = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Equipment, equipments);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Equipment);
				Iterator<Object> ITERATOR_e_0 = BOXED_equipments.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR_e_0.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Equipment e_0 = (Equipment) ITERATOR_e_0.next();
					/**
					 * e.id
					 */
					final /*@NonInvalid*/ String id = e_0.getId();
					//
					if (accumulator.includes(id) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(id);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC10_EnrollmentCapacity(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC10_EnrollmentCapacity";
		try {
			/**
			 *
			 * inv DC10_EnrollmentCapacity:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = schedules->forAll(s | s.course <> null implies s.course.registeredStudents <= self.capacity)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC10_ENROLLMENT_CAPACITY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Schedule> schedules = this.getSchedules();
					final /*@NonInvalid*/ OrderedSetValue BOXED_schedules = idResolver
							.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Schedule, schedules);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_schedules.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == null) {
								result = null;
							} else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							} else {
								throw (InvalidValueException) accumulator;
							}
							break;
						}
						/*@NonInvalid*/ Schedule s = (Schedule) ITERATOR_s.next();
						/**
						 * s.course <> null implies s.course.registeredStudents <= self.capacity
						 */
						final /*@NonInvalid*/ Boolean implies;
						final /*@NonInvalid*/ Course course = s.getCourse();
						final /*@NonInvalid*/ int registeredStudents = course.getRegisteredStudents();
						final /*@NonInvalid*/ IntegerValue BOXED_registeredStudents = ValueUtil
								.integerValueOf(registeredStudents);
						final /*@NonInvalid*/ int capacity = this.getCapacity();
						final /*@NonInvalid*/ IntegerValue BOXED_capacity = ValueUtil.integerValueOf(capacity);
						final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
								.evaluate(executor, BOXED_registeredStudents, BOXED_capacity).booleanValue();
						implies = le_0;
						//
						if (implies == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break; // Stop immediately
						} else if (implies == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
							; // Carry on
						} else if (implies == null) { // Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null; // Cache a null failure
							}
						} else { // Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC01_ClassroomIdNotEmpty(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC01_ClassroomIdNotEmpty";
		try {
			/**
			 *
			 * inv DC01_ClassroomIdNotEmpty:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = id <> null and id.size() > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC01_CLASSROOM_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ Boolean result;
				final /*@NonInvalid*/ String id = this.getId();
				final /*@NonInvalid*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(id);
				final /*@NonInvalid*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, size, ClassroomTables.INT_0).booleanValue();
				result = gt;
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC02_PositiveCapacity(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC02_PositiveCapacity";
		try {
			/**
			 *
			 * inv DC02_PositiveCapacity:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = capacity > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int capacity = this.getCapacity();
				final /*@NonInvalid*/ IntegerValue BOXED_capacity = ValueUtil.integerValueOf(capacity);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_capacity, ClassroomTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC09_NoScheduleConflict(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Classroom::DC09_NoScheduleConflict";
		try {
			/**
			 *
			 * inv DC09_NoScheduleConflict:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = schedules->forAll(s1, s2 | s1 <> s2 and s1.day = s2.day implies s1.endTime <= s2.startTime or s2.endTime <= s1.startTime)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ StandardLibrary standardLibrary = idResolver.getStandardLibrary();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.CLASSROOM___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Schedule> schedules = this.getSchedules();
					final /*@NonInvalid*/ OrderedSetValue BOXED_schedules = idResolver
							.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Schedule, schedules);
					final org.eclipse.ocl.pivot.Class TYPE_result_0 = executor.getStaticTypeOfValue(null,
							BOXED_schedules);
					final LibraryIterationExtension IMPL_result_0 = (LibraryIterationExtension) TYPE_result_0
							.lookupImplementation(standardLibrary, OCLstdlibTables.Operations._Collection__1_forAll);
					final /*@NonNull*/ Object ACC_result_0 = IMPL_result_0.createAccumulatorValue(executor,
							TypeId.BOOLEAN, TypeId.BOOLEAN);
					/**
					 * Implementation of the iterator body.
					 */
					final AbstractSimpleOperation BODY_result_0 = new AbstractSimpleOperation() {
						/**
						 * s1 <> s2 and s1.day = s2.day implies s1.endTime <= s2.startTime or s2.endTime <= s1.startTime
						 */
						@Override
						public /*@Nullable*/ Object evaluate(final Executor executor, final TypeId typeId,
								final /*@Nullable*/ Object /*@NonNull*/ [] sourceAndArgumentValues) {
							final /*@NonInvalid*/ OrderedSetValue BOXED_schedules = (OrderedSetValue) sourceAndArgumentValues[0];
							final /*@NonInvalid*/ Object s1 = sourceAndArgumentValues[1];
							final /*@NonInvalid*/ Object s2 = sourceAndArgumentValues[2];
							/*@Caught*/ Object CAUGHT_implies;
							try {
								/*@Caught*/ Object CAUGHT_and;
								try {
									final /*@NonInvalid*/ Schedule CAST_null = (Schedule) s1;
									final /*@NonInvalid*/ Schedule CAST_null_0 = (Schedule) s2;
									final /*@NonInvalid*/ boolean ne = (CAST_null != null)
											? !CAST_null.equals(CAST_null_0)
											: (CAST_null_0 != null);
									final /*@Thrown*/ Boolean and;
									if (!ne) {
										and = ValueUtil.FALSE_VALUE;
									} else {
										/*@Caught*/ Object CAUGHT_eq;
										try {
											if (CAST_null == null) {
												throw new InvalidValueException(
														"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::day\'");
											}
											final /*@Thrown*/ DayOfWeek day = CAST_null.getDay();
											if (CAST_null_0 == null) {
												throw new InvalidValueException(
														"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::day\'");
											}
											final /*@Thrown*/ DayOfWeek day_0 = CAST_null_0.getDay();
											final /*@Thrown*/ boolean eq = day.equals(day_0);
											CAUGHT_eq = eq;
										} catch (Exception e) {
											CAUGHT_eq = ValueUtil.createInvalidValue(e);
										}
										if (CAUGHT_eq == ValueUtil.FALSE_VALUE) {
											and = ValueUtil.FALSE_VALUE;
										} else {
											if (CAUGHT_eq instanceof InvalidValueException) {
												throw (InvalidValueException) CAUGHT_eq;
											}
											and = ValueUtil.TRUE_VALUE;
										}
									}
									CAUGHT_and = and;
								} catch (Exception e) {
									CAUGHT_and = ValueUtil.createInvalidValue(e);
								}
								final /*@Thrown*/ Boolean implies;
								if (CAUGHT_and == ValueUtil.FALSE_VALUE) {
									implies = ValueUtil.TRUE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_or;
									try {
										/*@Caught*/ Object CAUGHT_le_0;
										try {
											final /*@NonInvalid*/ Schedule CAST_null_3 = (Schedule) s1;
											if (CAST_null_3 == null) {
												throw new InvalidValueException(
														"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::endTime\'");
											}
											final /*@Thrown*/ int endTime = CAST_null_3.getEndTime();
											final /*@Thrown*/ IntegerValue BOXED_endTime = ValueUtil
													.integerValueOf(endTime);
											final /*@NonInvalid*/ Schedule CAST_null_4 = (Schedule) s2;
											if (CAST_null_4 == null) {
												throw new InvalidValueException(
														"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::startTime\'");
											}
											final /*@Thrown*/ int startTime = CAST_null_4.getStartTime();
											final /*@Thrown*/ IntegerValue BOXED_startTime = ValueUtil
													.integerValueOf(startTime);
											if (BOXED_startTime instanceof InvalidValueException) {
												throw (InvalidValueException) BOXED_startTime;
											}
											final /*@Thrown*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
													.evaluate(executor, BOXED_endTime, BOXED_startTime).booleanValue();
											CAUGHT_le_0 = le_0;
										} catch (Exception e) {
											CAUGHT_le_0 = ValueUtil.createInvalidValue(e);
										}
										final /*@Thrown*/ Boolean or;
										if (CAUGHT_le_0 == ValueUtil.TRUE_VALUE) {
											or = ValueUtil.TRUE_VALUE;
										} else {
											/*@Caught*/ Object CAUGHT_le_1;
											try {
												final /*@NonInvalid*/ Schedule CAST_null_5 = (Schedule) s2;
												if (CAST_null_5 == null) {
													throw new InvalidValueException(
															"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::endTime\'");
												}
												final /*@Thrown*/ int endTime_0 = CAST_null_5.getEndTime();
												final /*@Thrown*/ IntegerValue BOXED_endTime_0 = ValueUtil
														.integerValueOf(endTime_0);
												final /*@NonInvalid*/ Schedule CAST_null_6 = (Schedule) s1;
												if (CAST_null_6 == null) {
													throw new InvalidValueException(
															"Null source for \'\'http://www.hacettepe.edu.tr/cmp453/group12/classroom\'::Schedule::startTime\'");
												}
												final /*@Thrown*/ int startTime_0 = CAST_null_6.getStartTime();
												final /*@Thrown*/ IntegerValue BOXED_startTime_0 = ValueUtil
														.integerValueOf(startTime_0);
												if (BOXED_startTime_0 instanceof InvalidValueException) {
													throw (InvalidValueException) BOXED_startTime_0;
												}
												final /*@Thrown*/ boolean le_1 = OclComparableLessThanEqualOperation.INSTANCE
														.evaluate(executor, BOXED_endTime_0, BOXED_startTime_0)
														.booleanValue();
												CAUGHT_le_1 = le_1;
											} catch (Exception e) {
												CAUGHT_le_1 = ValueUtil.createInvalidValue(e);
											}
											if (CAUGHT_le_1 == ValueUtil.TRUE_VALUE) {
												or = ValueUtil.TRUE_VALUE;
											} else {
												if (CAUGHT_le_0 instanceof InvalidValueException) {
													throw (InvalidValueException) CAUGHT_le_0;
												}
												if (CAUGHT_le_1 instanceof InvalidValueException) {
													throw (InvalidValueException) CAUGHT_le_1;
												}
												or = ValueUtil.FALSE_VALUE;
											}
										}
										CAUGHT_or = or;
									} catch (Exception e) {
										CAUGHT_or = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_or == ValueUtil.TRUE_VALUE) {
										implies = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_and instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_and;
										}
										if (CAUGHT_or instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_or;
										}
										if ((CAUGHT_and == null) || (CAUGHT_or == null)) {
											implies = null;
										} else {
											implies = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_implies = implies;
							} catch (Exception e) {
								CAUGHT_implies = ValueUtil.createInvalidValue(e);
							}
							return CAUGHT_implies;
						}
					};
					final ExecutorMultipleIterationManager MGR_result_0 = new ExecutorMultipleIterationManager(executor,
							2, false, TypeId.BOOLEAN, BODY_result_0, BOXED_schedules, ACC_result_0);
					final /*@Thrown*/ Boolean result = (Boolean) IMPL_result_0.evaluateIteration(MGR_result_0);
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__SCHEDULES:
			return ((InternalEList<?>) getSchedules()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CLASSROOM__EQUIPMENTS:
			return ((InternalEList<?>) getEquipments()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.CLASSROOM__SENSORS:
			return ((InternalEList<?>) getSensors()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			return getId();
		case ClassroomPackage.CLASSROOM__NAME:
			return getName();
		case ClassroomPackage.CLASSROOM__CAPACITY:
			return getCapacity();
		case ClassroomPackage.CLASSROOM__FLOOR:
			return getFloor();
		case ClassroomPackage.CLASSROOM__SCHEDULES:
			return getSchedules();
		case ClassroomPackage.CLASSROOM__EQUIPMENTS:
			return getEquipments();
		case ClassroomPackage.CLASSROOM__SENSORS:
			return getSensors();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			setId((String) newValue);
			return;
		case ClassroomPackage.CLASSROOM__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.CLASSROOM__CAPACITY:
			setCapacity((Integer) newValue);
			return;
		case ClassroomPackage.CLASSROOM__FLOOR:
			setFloor((Integer) newValue);
			return;
		case ClassroomPackage.CLASSROOM__SCHEDULES:
			getSchedules().clear();
			getSchedules().addAll((Collection<? extends Schedule>) newValue);
			return;
		case ClassroomPackage.CLASSROOM__EQUIPMENTS:
			getEquipments().clear();
			getEquipments().addAll((Collection<? extends Equipment>) newValue);
			return;
		case ClassroomPackage.CLASSROOM__SENSORS:
			getSensors().clear();
			getSensors().addAll((Collection<? extends Sensor>) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			setId(ID_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__CAPACITY:
			setCapacity(CAPACITY_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__FLOOR:
			setFloor(FLOOR_EDEFAULT);
			return;
		case ClassroomPackage.CLASSROOM__SCHEDULES:
			getSchedules().clear();
			return;
		case ClassroomPackage.CLASSROOM__EQUIPMENTS:
			getEquipments().clear();
			return;
		case ClassroomPackage.CLASSROOM__SENSORS:
			getSensors().clear();
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case ClassroomPackage.CLASSROOM__ID:
			return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
		case ClassroomPackage.CLASSROOM__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.CLASSROOM__CAPACITY:
			return capacity != CAPACITY_EDEFAULT;
		case ClassroomPackage.CLASSROOM__FLOOR:
			return floor != FLOOR_EDEFAULT;
		case ClassroomPackage.CLASSROOM__SCHEDULES:
			return schedules != null && !schedules.isEmpty();
		case ClassroomPackage.CLASSROOM__EQUIPMENTS:
			return equipments != null && !equipments.isEmpty();
		case ClassroomPackage.CLASSROOM__SENSORS:
			return sensors != null && !sensors.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
		case ClassroomPackage.CLASSROOM___DC04_UNIQUE_SENSOR_ID__DIAGNOSTICCHAIN_MAP:
			return DC04_UniqueSensorId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC03_UNIQUE_EQUIPMENT_ID__DIAGNOSTICCHAIN_MAP:
			return DC03_UniqueEquipmentId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC10_ENROLLMENT_CAPACITY__DIAGNOSTICCHAIN_MAP:
			return DC10_EnrollmentCapacity((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC01_CLASSROOM_ID_NOT_EMPTY__DIAGNOSTICCHAIN_MAP:
			return DC01_ClassroomIdNotEmpty((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC02_POSITIVE_CAPACITY__DIAGNOSTICCHAIN_MAP:
			return DC02_PositiveCapacity((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.CLASSROOM___DC09_NO_SCHEDULE_CONFLICT__DIAGNOSTICCHAIN_MAP:
			return DC09_NoScheduleConflict((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (id: ");
		result.append(id);
		result.append(", name: ");
		result.append(name);
		result.append(", capacity: ");
		result.append(capacity);
		result.append(", floor: ");
		result.append(floor);
		result.append(')');
		return result.toString();
	}

} //ClassroomImpl
