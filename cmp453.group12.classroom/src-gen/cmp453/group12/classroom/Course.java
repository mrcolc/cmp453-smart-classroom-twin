/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Course</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.Course#getCode <em>Code</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Course#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Course#getRegisteredStudents <em>Registered Students</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getCourse()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NonNegativeEnrollment'"
 * @generated
 */
public interface Course extends EObject {
	/**
	 * Returns the value of the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Code</em>' attribute.
	 * @see #setCode(String)
	 * @see cmp453.group12.classroom.ClassroomPackage#getCourse_Code()
	 * @model required="true"
	 * @generated
	 */
	String getCode();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Course#getCode <em>Code</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Code</em>' attribute.
	 * @see #getCode()
	 * @generated
	 */
	void setCode(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group12.classroom.ClassroomPackage#getCourse_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Course#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Registered Students</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Registered Students</em>' attribute.
	 * @see #setRegisteredStudents(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getCourse_RegisteredStudents()
	 * @model required="true"
	 * @generated
	 */
	int getRegisteredStudents();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Course#getRegisteredStudents <em>Registered Students</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Registered Students</em>' attribute.
	 * @see #getRegisteredStudents()
	 * @generated
	 */
	void setRegisteredStudents(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='registeredStudents &gt;= 0'"
	 * @generated
	 */
	boolean NonNegativeEnrollment(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Course
