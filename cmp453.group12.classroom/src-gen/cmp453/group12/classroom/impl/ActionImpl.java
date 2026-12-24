/**
 */
package cmp453.group12.classroom.impl;

import cmp453.group12.classroom.Action;
import cmp453.group12.classroom.ActionType;
import cmp453.group12.classroom.ClassroomPackage;
import cmp453.group12.classroom.ClassroomTables;
import cmp453.group12.classroom.Equipment;
import cmp453.group12.classroom.HVACMode;
import cmp453.group12.classroom.NotificationService;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclAnyOclIsKindOfOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;

import org.eclipse.ocl.pivot.utilities.ClassUtil;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Action</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.impl.ActionImpl#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ActionImpl#getTargetMode <em>Target Mode</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ActionImpl#getMessage <em>Message</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ActionImpl#getTargetEquipment <em>Target Equipment</em>}</li>
 *   <li>{@link cmp453.group12.classroom.impl.ActionImpl#getTargetNotificationService <em>Target Notification Service</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActionImpl extends MinimalEObjectImpl.Container implements Action {
	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final ActionType TYPE_EDEFAULT = ActionType.TURN_ON;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected ActionType type = TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getTargetMode() <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMode()
	 * @generated
	 * @ordered
	 */
	protected static final HVACMode TARGET_MODE_EDEFAULT = HVACMode.OFF;

	/**
	 * The cached value of the '{@link #getTargetMode() <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMode()
	 * @generated
	 * @ordered
	 */
	protected HVACMode targetMode = TARGET_MODE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMessage() <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMessage()
	 * @generated
	 * @ordered
	 */
	protected static final String MESSAGE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMessage() <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMessage()
	 * @generated
	 * @ordered
	 */
	protected String message = MESSAGE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getTargetEquipment() <em>Target Equipment</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetEquipment()
	 * @generated
	 * @ordered
	 */
	protected Equipment targetEquipment;

	/**
	 * The cached value of the '{@link #getTargetNotificationService() <em>Target Notification Service</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetNotificationService()
	 * @generated
	 * @ordered
	 */
	protected NotificationService targetNotificationService;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.ACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ActionType getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(ActionType newType) {
		ActionType oldType = type;
		type = newType == null ? TYPE_EDEFAULT : newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.ACTION__TYPE, oldType, type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HVACMode getTargetMode() {
		return targetMode;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetMode(HVACMode newTargetMode) {
		HVACMode oldTargetMode = targetMode;
		targetMode = newTargetMode == null ? TARGET_MODE_EDEFAULT : newTargetMode;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.ACTION__TARGET_MODE, oldTargetMode,
					targetMode));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMessage() {
		return message;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMessage(String newMessage) {
		String oldMessage = message;
		message = newMessage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.ACTION__MESSAGE, oldMessage,
					message));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Equipment getTargetEquipment() {
		if (targetEquipment != null && targetEquipment.eIsProxy()) {
			InternalEObject oldTargetEquipment = (InternalEObject) targetEquipment;
			targetEquipment = (Equipment) eResolveProxy(oldTargetEquipment);
			if (targetEquipment != oldTargetEquipment) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ClassroomPackage.ACTION__TARGET_EQUIPMENT,
							oldTargetEquipment, targetEquipment));
			}
		}
		return targetEquipment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Equipment basicGetTargetEquipment() {
		return targetEquipment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetEquipment(Equipment newTargetEquipment) {
		Equipment oldTargetEquipment = targetEquipment;
		targetEquipment = newTargetEquipment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.ACTION__TARGET_EQUIPMENT,
					oldTargetEquipment, targetEquipment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationService getTargetNotificationService() {
		if (targetNotificationService != null && targetNotificationService.eIsProxy()) {
			InternalEObject oldTargetNotificationService = (InternalEObject) targetNotificationService;
			targetNotificationService = (NotificationService) eResolveProxy(oldTargetNotificationService);
			if (targetNotificationService != oldTargetNotificationService) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE,
							ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE, oldTargetNotificationService,
							targetNotificationService));
			}
		}
		return targetNotificationService;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationService basicGetTargetNotificationService() {
		return targetNotificationService;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetNotificationService(NotificationService newTargetNotificationService) {
		NotificationService oldTargetNotificationService = targetNotificationService;
		targetNotificationService = newTargetNotificationService;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE,
					oldTargetNotificationService, targetNotificationService));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DC13_ValidActionTarget(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Action::DC13_ValidActionTarget";
		try {
			/**
			 *
			 * inv DC13_ValidActionTarget:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = (type <> ActionType::NOTIFY implies targetEquipment <> null and targetNotificationService = null
			 *         ) and
			 *         (type = ActionType::NOTIFY implies targetNotificationService <> null and targetEquipment = null
			 *         )
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.ACTION___DC13_VALID_ACTION_TARGET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					/*@Caught*/ Object CAUGHT_implies;
					try {
						final /*@NonInvalid*/ ActionType type = this.getType();
						final /*@NonInvalid*/ EnumerationLiteralId BOXED_type = ClassroomTables.ENUMid_ActionType
								.getEnumerationLiteralId(ClassUtil.nonNullState(type.getName()));
						final /*@NonInvalid*/ boolean ne = BOXED_type != ClassroomTables.ELITid_NOTIFY;
						final /*@Thrown*/ Boolean implies;
						if (!ne) {
							implies = ValueUtil.TRUE_VALUE;
						} else {
							final /*@NonInvalid*/ Equipment targetEquipment = this.getTargetEquipment();
							final /*@NonInvalid*/ boolean ne_0 = targetEquipment != null;
							final /*@NonInvalid*/ Boolean and;
							if (!ne_0) {
								and = ValueUtil.FALSE_VALUE;
							} else {
								final /*@NonInvalid*/ NotificationService targetNotificationService = this
										.getTargetNotificationService();
								final /*@NonInvalid*/ boolean eq = targetNotificationService == null;
								if (!eq) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									and = ValueUtil.TRUE_VALUE;
								}
							}
							if (and == ValueUtil.TRUE_VALUE) {
								implies = ValueUtil.TRUE_VALUE;
							} else {
								if (and == null) {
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
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_implies_0;
						try {
							final /*@NonInvalid*/ ActionType type_0 = this.getType();
							final /*@NonInvalid*/ EnumerationLiteralId BOXED_type_0 = ClassroomTables.ENUMid_ActionType
									.getEnumerationLiteralId(ClassUtil.nonNullState(type_0.getName()));
							final /*@NonInvalid*/ boolean eq_0 = BOXED_type_0 == ClassroomTables.ELITid_NOTIFY;
							final /*@Thrown*/ Boolean implies_0;
							if (!eq_0) {
								implies_0 = ValueUtil.TRUE_VALUE;
							} else {
								final /*@NonInvalid*/ NotificationService targetNotificationService_0 = this
										.getTargetNotificationService();
								final /*@NonInvalid*/ boolean ne_1 = targetNotificationService_0 != null;
								final /*@NonInvalid*/ Boolean and_0;
								if (!ne_1) {
									and_0 = ValueUtil.FALSE_VALUE;
								} else {
									final /*@NonInvalid*/ Equipment targetEquipment_0 = this.getTargetEquipment();
									final /*@NonInvalid*/ boolean eq_1 = targetEquipment_0 == null;
									if (!eq_1) {
										and_0 = ValueUtil.FALSE_VALUE;
									} else {
										and_0 = ValueUtil.TRUE_VALUE;
									}
								}
								if (and_0 == ValueUtil.TRUE_VALUE) {
									implies_0 = ValueUtil.TRUE_VALUE;
								} else {
									if (and_0 == null) {
										implies_0 = null;
									} else {
										implies_0 = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_implies_0 = implies_0;
						} catch (Exception e) {
							CAUGHT_implies_0 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_implies_0 == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_implies instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_implies;
							}
							if (CAUGHT_implies_0 instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_implies_0;
							}
							if ((CAUGHT_implies == null) || (CAUGHT_implies_0 == null)) {
								result = null;
							} else {
								result = ValueUtil.TRUE_VALUE;
							}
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
	public boolean DC14_ValidHVACMode(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Action::DC14_ValidHVACMode";
		try {
			/**
			 *
			 * inv DC14_ValidHVACMode:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = type = ActionType::SET_MODE implies targetEquipment <> null and
			 *         targetEquipment.oclIsKindOf(HVAC)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.ACTION___DC14_VALID_HVAC_MODE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ ActionType type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_type = ClassroomTables.ENUMid_ActionType
							.getEnumerationLiteralId(ClassUtil.nonNullState(type.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_type == ClassroomTables.ELITid_SET_MODE;
					final /*@Thrown*/ Boolean result;
					if (!eq) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_and;
						try {
							final /*@NonInvalid*/ Equipment targetEquipment = this.getTargetEquipment();
							final /*@NonInvalid*/ boolean ne = targetEquipment != null;
							final /*@Thrown*/ Boolean and;
							if (!ne) {
								and = ValueUtil.FALSE_VALUE;
							} else {
								/*@Caught*/ Object CAUGHT_oclIsKindOf;
								try {
									final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_classroom_c_c_HVAC = idResolver
											.getClass(ClassroomTables.CLSSid_HVAC, null);
									final /*@Thrown*/ boolean oclIsKindOf = OclAnyOclIsKindOfOperation.INSTANCE
											.evaluate(executor, targetEquipment, TYP_classroom_c_c_HVAC).booleanValue();
									CAUGHT_oclIsKindOf = oclIsKindOf;
								} catch (Exception e) {
									CAUGHT_oclIsKindOf = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_oclIsKindOf == ValueUtil.FALSE_VALUE) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									if (CAUGHT_oclIsKindOf instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_oclIsKindOf;
									}
									and = ValueUtil.TRUE_VALUE;
								}
							}
							CAUGHT_and = and;
						} catch (Exception e) {
							CAUGHT_and = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_and == ValueUtil.TRUE_VALUE) {
							result = ValueUtil.TRUE_VALUE;
						} else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_and;
							}
							if (CAUGHT_and == null) {
								result = null;
							} else {
								result = ValueUtil.FALSE_VALUE;
							}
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
	public boolean NotifyHasMessage(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Action::NotifyHasMessage";
		try {
			/**
			 *
			 * inv NotifyHasMessage:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = type = ActionType::NOTIFY implies message <> null and
			 *         message.size() > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.ACTION___NOTIFY_HAS_MESSAGE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ ActionType type = this.getType();
					final /*@NonInvalid*/ EnumerationLiteralId BOXED_type = ClassroomTables.ENUMid_ActionType
							.getEnumerationLiteralId(ClassUtil.nonNullState(type.getName()));
					final /*@NonInvalid*/ boolean eq = BOXED_type == ClassroomTables.ELITid_NOTIFY;
					final /*@Thrown*/ Boolean result;
					if (!eq) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_and;
						try {
							final /*@NonInvalid*/ String message_0 = this.getMessage();
							final /*@NonInvalid*/ boolean ne = message_0 != null;
							final /*@Thrown*/ Boolean and;
							if (!ne) {
								and = ValueUtil.FALSE_VALUE;
							} else {
								/*@Caught*/ Object CAUGHT_gt;
								try {
									if (message_0 == null) {
										throw new InvalidValueException(
												"Null \'\'String\'\' rather than \'\'OclVoid\'\' value required");
									}
									final /*@Thrown*/ IntegerValue size = StringSizeOperation.INSTANCE
											.evaluate(message_0);
									final /*@Thrown*/ boolean gt = OclComparableGreaterThanOperation.INSTANCE
											.evaluate(executor, size, ClassroomTables.INT_0).booleanValue();
									CAUGHT_gt = gt;
								} catch (Exception e) {
									CAUGHT_gt = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_gt == ValueUtil.FALSE_VALUE) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									if (CAUGHT_gt instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_gt;
									}
									and = ValueUtil.TRUE_VALUE;
								}
							}
							CAUGHT_and = and;
						} catch (Exception e) {
							CAUGHT_and = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_and == ValueUtil.TRUE_VALUE) {
							result = ValueUtil.TRUE_VALUE;
						} else {
							if (CAUGHT_and instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_and;
							}
							if (CAUGHT_and == null) {
								result = null;
							} else {
								result = ValueUtil.FALSE_VALUE;
							}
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.ACTION__TYPE:
			return getType();
		case ClassroomPackage.ACTION__TARGET_MODE:
			return getTargetMode();
		case ClassroomPackage.ACTION__MESSAGE:
			return getMessage();
		case ClassroomPackage.ACTION__TARGET_EQUIPMENT:
			if (resolve)
				return getTargetEquipment();
			return basicGetTargetEquipment();
		case ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE:
			if (resolve)
				return getTargetNotificationService();
			return basicGetTargetNotificationService();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ClassroomPackage.ACTION__TYPE:
			setType((ActionType) newValue);
			return;
		case ClassroomPackage.ACTION__TARGET_MODE:
			setTargetMode((HVACMode) newValue);
			return;
		case ClassroomPackage.ACTION__MESSAGE:
			setMessage((String) newValue);
			return;
		case ClassroomPackage.ACTION__TARGET_EQUIPMENT:
			setTargetEquipment((Equipment) newValue);
			return;
		case ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE:
			setTargetNotificationService((NotificationService) newValue);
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
		case ClassroomPackage.ACTION__TYPE:
			setType(TYPE_EDEFAULT);
			return;
		case ClassroomPackage.ACTION__TARGET_MODE:
			setTargetMode(TARGET_MODE_EDEFAULT);
			return;
		case ClassroomPackage.ACTION__MESSAGE:
			setMessage(MESSAGE_EDEFAULT);
			return;
		case ClassroomPackage.ACTION__TARGET_EQUIPMENT:
			setTargetEquipment((Equipment) null);
			return;
		case ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE:
			setTargetNotificationService((NotificationService) null);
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
		case ClassroomPackage.ACTION__TYPE:
			return type != TYPE_EDEFAULT;
		case ClassroomPackage.ACTION__TARGET_MODE:
			return targetMode != TARGET_MODE_EDEFAULT;
		case ClassroomPackage.ACTION__MESSAGE:
			return MESSAGE_EDEFAULT == null ? message != null : !MESSAGE_EDEFAULT.equals(message);
		case ClassroomPackage.ACTION__TARGET_EQUIPMENT:
			return targetEquipment != null;
		case ClassroomPackage.ACTION__TARGET_NOTIFICATION_SERVICE:
			return targetNotificationService != null;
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
		case ClassroomPackage.ACTION___DC13_VALID_ACTION_TARGET__DIAGNOSTICCHAIN_MAP:
			return DC13_ValidActionTarget((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.ACTION___DC14_VALID_HVAC_MODE__DIAGNOSTICCHAIN_MAP:
			return DC14_ValidHVACMode((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case ClassroomPackage.ACTION___NOTIFY_HAS_MESSAGE__DIAGNOSTICCHAIN_MAP:
			return NotifyHasMessage((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (type: ");
		result.append(type);
		result.append(", targetMode: ");
		result.append(targetMode);
		result.append(", message: ");
		result.append(message);
		result.append(')');
		return result.toString();
	}

} //ActionImpl
