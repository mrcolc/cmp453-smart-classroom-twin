/**
 */
package cmp453.group12.classroom.impl;

import cmp453.group12.classroom.Action;
import cmp453.group12.classroom.AutomationRule;
import cmp453.group12.classroom.Classroom;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.ClassroomTables;
import cmp453.group12.classroom.Condition;
import cmp453.group12.classroom.Equipment;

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

import org.eclipse.ocl.pivot.library.collection.CollectionIncludesOperation;
import org.eclipse.ocl.pivot.library.collection.CollectionNotEmptyOperation;

import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.messages.PivotMessages;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Automation Rule</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.impl.AutomationRuleImpl#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.AutomationRuleImpl#getConditions <em>Conditions</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.AutomationRuleImpl#getActions <em>Actions</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.AutomationRuleImpl#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AutomationRuleImpl extends MinimalEObjectImpl.Container implements AutomationRule {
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
	 * The cached value of the '{@link #getConditions() <em>Conditions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConditions()
	 * @generated
	 * @ordered
	 */
	protected EList<Condition> conditions;

	/**
	 * The cached value of the '{@link #getActions() <em>Actions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActions()
	 * @generated
	 * @ordered
	 */
	protected EList<Action> actions;

	/**
	 * The cached value of the '{@link #getClassroom() <em>Classroom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClassroom()
	 * @generated
	 * @ordered
	 */
	protected Classroom classroom;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AutomationRuleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.AUTOMATION_RULE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.AUTOMATION_RULE__NAME, oldName,
					name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Condition> getConditions() {
		if (conditions == null) {
			conditions = new EObjectContainmentEList<Condition>(Condition.class, this,
					ClassroomPackage.AUTOMATION_RULE__CONDITIONS);
		}
		return conditions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Action> getActions() {
		if (actions == null) {
			actions = new EObjectContainmentEList<Action>(Action.class, this,
					ClassroomPackage.AUTOMATION_RULE__ACTIONS);
		}
		return actions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Classroom getClassroom() {
		if (classroom != null && classroom.eIsProxy()) {
			InternalEObject oldClassroom = (InternalEObject) classroom;
			classroom = (Classroom) eResolveProxy(oldClassroom);
			if (classroom != oldClassroom) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE,
							ClassroomPackage.AUTOMATION_RULE__CLASSROOM, oldClassroom, classroom));
			}
		}
		return classroom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Classroom basicGetClassroom() {
		return classroom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setClassroom(Classroom newClassroom) {
		Classroom oldClassroom = classroom;
		classroom = newClassroom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.AUTOMATION_RULE__CLASSROOM,
					oldClassroom, classroom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC12_RuleCompleteness(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "AutomationRule::DC12_RuleCompleteness";
		try {
			/**
			 *
			 * inv DC12_RuleCompleteness:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = conditions->notEmpty() and actions->notEmpty()
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.AUTOMATION_RULE___DC12_RULE_COMPLETENESS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Condition> conditions = this.getConditions();
				final /*@NonInvalid*/ OrderedSetValue BOXED_conditions = idResolver
						.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Condition, conditions);
				final /*@NonInvalid*/ boolean notEmpty = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_conditions)
						.booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!notEmpty) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ List<Action> actions = this.getActions();
					final /*@NonInvalid*/ OrderedSetValue BOXED_actions = idResolver
							.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Action, actions);
					final /*@NonInvalid*/ boolean notEmpty_0 = CollectionNotEmptyOperation.INSTANCE
							.evaluate(BOXED_actions).booleanValue();
					if (!notEmpty_0) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						result = ValueUtil.TRUE_VALUE;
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
	public boolean DC13_ActionTargetInClassroom(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "AutomationRule::DC13_ActionTargetInClassroom";
		try {
			/**
			 *
			 * inv DC13_ActionTargetInClassroom:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = classroom <> null implies
			 *         actions->forAll(a | a.targetEquipment <> null implies
			 *           classroom.equipments->includes(a.targetEquipment))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.AUTOMATION_RULE___DC13_ACTION_TARGET_IN_CLASSROOM__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@Thrown*/ Boolean result;
					/*@Caught*/ Object CAUGHT_forAll;
					try {
						final /*@NonInvalid*/ List<Action> actions = this.getActions();
						final /*@NonInvalid*/ OrderedSetValue BOXED_actions = idResolver
								.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Action, actions);
						/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_a = BOXED_actions.iterator();
						/*@Thrown*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_a.hasNext()) {
								if (accumulator == null) {
									forAll = null;
								} else if (accumulator == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator;
								}
								break;
							}
							/*@NonInvalid*/ Action a = (Action) ITERATOR_a.next();
							/**
							 * a.targetEquipment <> null implies
							 * classroom.equipments->includes(a.targetEquipment)
							 */
							/*@Caught*/ Object CAUGHT_implies;
							try {
								final /*@NonInvalid*/ Equipment targetEquipment = a.getTargetEquipment();
								final /*@NonInvalid*/ boolean ne = targetEquipment != null;
								final /*@Thrown*/ Boolean implies;
								if (!ne) {
									implies = ValueUtil.TRUE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_includes;
									try {
										final /*@NonInvalid*/ Classroom classroom = this.getClassroom();
										final /*@NonInvalid*/ List<Equipment> equipments = classroom.getEquipments();
										final /*@NonInvalid*/ OrderedSetValue BOXED_equipments = idResolver
												.createOrderedSetOfAll(ClassroomTables.ORD_CLSSid_Equipment,
														equipments);
										final /*@Thrown*/ boolean includes = CollectionIncludesOperation.INSTANCE
												.evaluate(BOXED_equipments, targetEquipment).booleanValue();
										CAUGHT_includes = includes;
									} catch (Exception e) {
										CAUGHT_includes = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_includes == ValueUtil.TRUE_VALUE) {
										implies = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_includes instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_includes;
										}
										implies = ValueUtil.FALSE_VALUE;
									}
								}
								CAUGHT_implies = implies;
							} catch (Exception e) {
								CAUGHT_implies = ValueUtil.createInvalidValue(e);
							}
							//
							if (CAUGHT_implies == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
								forAll = ValueUtil.FALSE_VALUE;
								break; // Stop immediately
							} else if (CAUGHT_implies == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
								; // Carry on
							} else if (CAUGHT_implies == null) { // Abnormal null body evaluation result
								if (accumulator == ValueUtil.TRUE_VALUE) {
									accumulator = null; // Cache a null failure
								}
							} else if (CAUGHT_implies instanceof InvalidValueException) { // Abnormal exception evaluation result
								accumulator = CAUGHT_implies; // Cache an exception failure
							} else { // Impossible badly typed result
								accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
							}
						}
						CAUGHT_forAll = forAll;
					} catch (Exception e) {
						CAUGHT_forAll = ValueUtil.createInvalidValue(e);
					}
					if (CAUGHT_forAll instanceof InvalidValueException) {
						throw (InvalidValueException) CAUGHT_forAll;
					}
					result = (Boolean) CAUGHT_forAll;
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
		case ClassroomPackage.AUTOMATION_RULE__CONDITIONS:
			return ((InternalEList<?>) getConditions()).basicRemove(otherEnd, msgs);
		case ClassroomPackage.AUTOMATION_RULE__ACTIONS:
			return ((InternalEList<?>) getActions()).basicRemove(otherEnd, msgs);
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
		case ClassroomPackage.AUTOMATION_RULE__NAME:
			return getName();
		case ClassroomPackage.AUTOMATION_RULE__CONDITIONS:
			return getConditions();
		case ClassroomPackage.AUTOMATION_RULE__ACTIONS:
			return getActions();
		case ClassroomPackage.AUTOMATION_RULE__CLASSROOM:
			if (resolve)
				return getClassroom();
			return basicGetClassroom();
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
		case ClassroomPackage.AUTOMATION_RULE__NAME:
			setName((String) newValue);
			return;
		case ClassroomPackage.AUTOMATION_RULE__CONDITIONS:
			getConditions().clear();
			getConditions().addAll((Collection<? extends Condition>) newValue);
			return;
		case ClassroomPackage.AUTOMATION_RULE__ACTIONS:
			getActions().clear();
			getActions().addAll((Collection<? extends Action>) newValue);
			return;
		case ClassroomPackage.AUTOMATION_RULE__CLASSROOM:
			setClassroom((Classroom) newValue);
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
		case ClassroomPackage.AUTOMATION_RULE__NAME:
			setName(NAME_EDEFAULT);
			return;
		case ClassroomPackage.AUTOMATION_RULE__CONDITIONS:
			getConditions().clear();
			return;
		case ClassroomPackage.AUTOMATION_RULE__ACTIONS:
			getActions().clear();
			return;
		case ClassroomPackage.AUTOMATION_RULE__CLASSROOM:
			setClassroom((Classroom) null);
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
		case ClassroomPackage.AUTOMATION_RULE__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case ClassroomPackage.AUTOMATION_RULE__CONDITIONS:
			return conditions != null && !conditions.isEmpty();
		case ClassroomPackage.AUTOMATION_RULE__ACTIONS:
			return actions != null && !actions.isEmpty();
		case ClassroomPackage.AUTOMATION_RULE__CLASSROOM:
			return classroom != null;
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
		case ClassroomPackage.AUTOMATION_RULE___DC12_RULE_COMPLETENESS__DIAGNOSTICCHAIN_MAP:
			return DC12_RuleCompleteness((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.AUTOMATION_RULE___DC13_ACTION_TARGET_IN_CLASSROOM__DIAGNOSTICCHAIN_MAP:
			return DC13_ActionTargetInClassroom((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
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

} //AutomationRuleImpl
