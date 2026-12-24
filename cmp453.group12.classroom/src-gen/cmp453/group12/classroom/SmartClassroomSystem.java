/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Smart Classroom System</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getClassrooms <em>Classrooms</em>}</li>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getCourses <em>Courses</em>}</li>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getSimulation <em>Simulation</em>}</li>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getNotificationService <em>Notification Service</em>}</li>
 *   <li>{@link cmp453.group12.classroom.SmartClassroomSystem#getAutomationrules <em>Automationrules</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC01_UniqueClassroomId'"
 * @generated
 */
public interface SmartClassroomSystem extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.SmartClassroomSystem#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Classrooms</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group12.classroom.Classroom}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classrooms</em>' containment reference list.
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_Classrooms()
	 * @model containment="true"
	 * @generated
	 */
	EList<Classroom> getClassrooms();

	/**
	 * Returns the value of the '<em><b>Courses</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group12.classroom.Course}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Courses</em>' containment reference list.
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_Courses()
	 * @model containment="true"
	 * @generated
	 */
	EList<Course> getCourses();

	/**
	 * Returns the value of the '<em><b>Simulation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Simulation</em>' containment reference.
	 * @see #setSimulation(Simulation)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_Simulation()
	 * @model containment="true"
	 * @generated
	 */
	Simulation getSimulation();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.SmartClassroomSystem#getSimulation <em>Simulation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Simulation</em>' containment reference.
	 * @see #getSimulation()
	 * @generated
	 */
	void setSimulation(Simulation value);

	/**
	 * Returns the value of the '<em><b>Notification Service</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Notification Service</em>' containment reference.
	 * @see #setNotificationService(NotificationService)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_NotificationService()
	 * @model containment="true"
	 * @generated
	 */
	NotificationService getNotificationService();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.SmartClassroomSystem#getNotificationService <em>Notification Service</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Notification Service</em>' containment reference.
	 * @see #getNotificationService()
	 * @generated
	 */
	void setNotificationService(NotificationService value);

	/**
	 * Returns the value of the '<em><b>Automationrules</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group12.classroom.AutomationRule}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Automationrules</em>' containment reference list.
	 * @see cmp453.group12.classroom.ClassroomPackage#getSmartClassroomSystem_Automationrules()
	 * @model containment="true"
	 * @generated
	 */
	EList<AutomationRule> getAutomationrules();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='automationrules-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueRuleName(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='courses-&gt;isUnique(code)'"
	 * @generated
	 */
	boolean UniqueCourseCode(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='classrooms-&gt;isUnique(id)'"
	 * @generated
	 */
	boolean DC01_UniqueClassroomId(DiagnosticChain diagnostics, Map<Object, Object> context);

} // SmartClassroomSystem
