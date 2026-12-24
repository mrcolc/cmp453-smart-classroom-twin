/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.Action#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Action#getTargetMode <em>Target Mode</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Action#getMessage <em>Message</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Action#getTargetEquipment <em>Target Equipment</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Action#getTargetNotificationService <em>Target Notification Service</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getAction()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NotifyHasMessage'"
 * @generated
 */
public interface Action extends EObject {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.ActionType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see cmp453.group12.classroom.ActionType
	 * @see #setType(ActionType)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAction_Type()
	 * @model required="true"
	 * @generated
	 */
	ActionType getType();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Action#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see cmp453.group12.classroom.ActionType
	 * @see #getType()
	 * @generated
	 */
	void setType(ActionType value);

	/**
	 * Returns the value of the '<em><b>Target Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.HVACMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Mode</em>' attribute.
	 * @see cmp453.group12.classroom.HVACMode
	 * @see #setTargetMode(HVACMode)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAction_TargetMode()
	 * @model
	 * @generated
	 */
	HVACMode getTargetMode();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Action#getTargetMode <em>Target Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Mode</em>' attribute.
	 * @see cmp453.group12.classroom.HVACMode
	 * @see #getTargetMode()
	 * @generated
	 */
	void setTargetMode(HVACMode value);

	/**
	 * Returns the value of the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Message</em>' attribute.
	 * @see #setMessage(String)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAction_Message()
	 * @model
	 * @generated
	 */
	String getMessage();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Action#getMessage <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Message</em>' attribute.
	 * @see #getMessage()
	 * @generated
	 */
	void setMessage(String value);

	/**
	 * Returns the value of the '<em><b>Target Equipment</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Equipment</em>' reference.
	 * @see #setTargetEquipment(Equipment)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAction_TargetEquipment()
	 * @model
	 * @generated
	 */
	Equipment getTargetEquipment();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Action#getTargetEquipment <em>Target Equipment</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Equipment</em>' reference.
	 * @see #getTargetEquipment()
	 * @generated
	 */
	void setTargetEquipment(Equipment value);

	/**
	 * Returns the value of the '<em><b>Target Notification Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Notification Service</em>' reference.
	 * @see #setTargetNotificationService(NotificationService)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAction_TargetNotificationService()
	 * @model
	 * @generated
	 */
	NotificationService getTargetNotificationService();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Action#getTargetNotificationService <em>Target Notification Service</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Notification Service</em>' reference.
	 * @see #getTargetNotificationService()
	 * @generated
	 */
	void setTargetNotificationService(NotificationService value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='(type &lt;&gt; ActionType::NOTIFY implies (targetEquipment &lt;&gt; null and targetNotificationService = null)) and (type = ActionType::NOTIFY implies (targetNotificationService &lt;&gt; null and targetEquipment = null))'"
	 * @generated
	 */
	boolean DC13_ValidActionTarget(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='type = ActionType::SET_MODE implies (targetEquipment &lt;&gt; null and targetEquipment.oclIsKindOf(HVAC))'"
	 * @generated
	 */
	boolean DC14_ValidHVACMode(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='type = ActionType::NOTIFY implies (message &lt;&gt; null and message.size() &gt; 0)'"
	 * @generated
	 */
	boolean NotifyHasMessage(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Action
