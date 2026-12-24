/**
 */
package cmp453.group12.classroom.impl;

import cmp453.group12.classroom.AutomationRule;
import cmp453.group12.classroom.Classroom;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.ClassroomTables;
import cmp453.group12.classroom.Course;
import cmp453.group12.classroom.NotificationService;
import cmp453.group12.classroom.Simulation;
import cmp453.group12.classroom.SmartClassroomSystem;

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

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Smart Classroom System</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getClassrooms <em>Classrooms</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getCourses <em>Courses</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getSimulation <em>Simulation</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getNotificationService <em>Notification Service</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.SmartClassroomSystemImpl#getAutomationrules <em>Automationrules</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SmartClassroomSystemImpl extends MinimalEObjectImpl.Container implements SmartClassroomSystem {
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
	 * The cached value of the '{@link #getClassrooms() <em>Classrooms</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClassrooms()
	 * @generated
	 * @ordered
	 */
	protected EList<Classroom> classrooms;

	/**
	 * The cached value of the '{@link #getCourses() <em>Courses</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCourses()
	 * @generated
	 * @ordered
	 */
	protected EList<Course> courses;

	/**
	 * The cached value of the '{@link #getSimulation() <em>Simulation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSimulation()
	 * @generated
	 * @ordered
	 */
	protected Simulation simulation;

	/**
	 * The cached value of the '{@link #getNotificationService() <em>Notification Service</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNotificationService()
	 * @generated
	 * @ordered
	 */
	protected NotificationService notificationService;

	/**
	 * The cached value of the '{@link #getAutomationrules() <em>Automationrules</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAutomationrules()
	 * @generated
	 * @ordered
	 */
	protected EList<AutomationRule> automationrules;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SmartClassroomSystemImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME,
					oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Classroom> getClassrooms() {
		if (classrooms == null) {
			classrooms = new EObjectContainmentEList<Classroom>(Classroom.class, this,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS);
		}
		return classrooms;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Course> getCourses() {
		if (courses == null) {
			courses = new EObjectContainmentEList<Course>(Course.class, this,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES);
		}
		return courses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Simulation getSimulation() {
		return simulation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSimulation(Simulation newSimulation, NotificationChain msgs) {
		Simulation oldSimulation = simulation;
		simulation = newSimulation;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION, oldSimulation, newSimulation);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSimulation(Simulation newSimulation) {
		if (newSimulation != simulation) {
			NotificationChain msgs = null;
			if (simulation != null)
				msgs = ((InternalEObject) simulation).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION, null, msgs);
			if (newSimulation != null)
				msgs = ((InternalEObject) newSimulation).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION, null, msgs);
			msgs = basicSetSimulation(newSimulation, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION,
					newSimulation, newSimulation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationService getNotificationService() {
		return notificationService;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetNotificationService(NotificationService newNotificationService,
			NotificationChain msgs) {
		NotificationService oldNotificationService = notificationService;
		notificationService = newNotificationService;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE, oldNotificationService,
					newNotificationService);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNotificationService(NotificationService newNotificationService) {
		if (newNotificationService != notificationService) {
			NotificationChain msgs = null;
			if (notificationService != null)
				msgs = ((InternalEObject) notificationService).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE, null,
						msgs);
			if (newNotificationService != null)
				msgs = ((InternalEObject) newNotificationService).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE, null,
						msgs);
			msgs = basicSetNotificationService(newNotificationService, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE, newNotificationService,
					newNotificationService));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<AutomationRule> getAutomationrules() {
		if (automationrules == null) {
			automationrules = new EObjectContainmentEList<AutomationRule>(AutomationRule.class, this,
					ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES);
		}
		return automationrules;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueRuleName(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SmartClassroomSystem::UniqueRuleName";
		try {
			/**
			 *
			 * inv UniqueRuleName:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = automationrules->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM___UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<AutomationRule> automationrules = this.getAutomationrules();
				final /*@NonInvalid*/ OrderedSetValue BOXED_automationrules = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_AutomationRule, automationrules);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_AutomationRule);
				Iterator<Object> ITERATOR__1 = BOXED_automationrules.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ AutomationRule _1 = (AutomationRule) ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(name);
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
	public boolean UniqueCourseCode(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SmartClassroomSystem::UniqueCourseCode";
		try {
			/**
			 *
			 * inv UniqueCourseCode:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = courses->isUnique(code)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM___UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Course> courses = this.getCourses();
				final /*@NonInvalid*/ OrderedSetValue BOXED_courses = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Course, courses);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Course);
				Iterator<Object> ITERATOR__1 = BOXED_courses.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Course _1 = (Course) ITERATOR__1.next();
					/**
					 * code
					 */
					final /*@NonInvalid*/ String code = _1.getCode();
					//
					if (accumulator.includes(code) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(code);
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
	public boolean DC01_UniqueClassroomId(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SmartClassroomSystem::DC01_UniqueClassroomId";
		try {
			/**
			 *
			 * inv DC01_UniqueClassroomId:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = classrooms->isUnique(id)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SMART_CLASSROOM_SYSTEM___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Classroom> classrooms = this.getClassrooms();
				final /*@NonInvalid*/ OrderedSetValue BOXED_classrooms = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Classroom, classrooms);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(ClassroomTables.ORD_CLSSid_Classroom);
				Iterator<Object> ITERATOR__1 = BOXED_classrooms.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Classroom _1 = (Classroom) ITERATOR__1.next();
					/**
					 * id
					 */
					final /*@NonInvalid*/ String id = _1.getId();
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
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
			return ((InternalEList<?>) getClassrooms()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
			return ((InternalEList<?>) getCourses()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
			return basicSetSimulation(null, msgs);
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
			return basicSetNotificationService(null, msgs);
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			return ((InternalEList<?>) getAutomationrules()).basicRemove(otherEnd, msgs);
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
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME:
			return getName();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
			return getClassrooms();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
			return getCourses();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
			return getSimulation();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
			return getNotificationService();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			return getAutomationrules();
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
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
			getClassrooms().clear();
			getClassrooms().addAll((Collection<? extends Classroom>) newValue);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
			getCourses().clear();
			getCourses().addAll((Collection<? extends Course>) newValue);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
			setSimulation((Simulation) newValue);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
			setNotificationService((NotificationService) newValue);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			getAutomationrules().clear();
			getAutomationrules().addAll((Collection<? extends AutomationRule>) newValue);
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
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
			getClassrooms().clear();
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
			getCourses().clear();
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
			setSimulation((Simulation) null);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
			setNotificationService((NotificationService) null);
			return;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			getAutomationrules().clear();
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
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__CLASSROOMS:
			return classrooms != null && !classrooms.isEmpty();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__COURSES:
			return courses != null && !courses.isEmpty();
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__SIMULATION:
			return simulation != null;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__NOTIFICATION_SERVICE:
			return notificationService != null;
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM__AUTOMATIONRULES:
			return automationrules != null && !automationrules.isEmpty();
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
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM___UNIQUE_RULE_NAME__DIAGNOSTICCHAIN_MAP:
			return UniqueRuleName((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM___UNIQUE_COURSE_CODE__DIAGNOSTICCHAIN_MAP:
			return UniqueCourseCode((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.SMART_CLASSROOM_SYSTEM___DC01_UNIQUE_CLASSROOM_ID__DIAGNOSTICCHAIN_MAP:
			return DC01_UniqueClassroomId((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //SmartClassroomSystemImpl
