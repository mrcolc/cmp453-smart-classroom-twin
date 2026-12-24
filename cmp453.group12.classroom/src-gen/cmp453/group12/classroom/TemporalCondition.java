/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Temporal Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.TemporalCondition#getDurationMinutes <em>Duration Minutes</em>}</li>
 *   <li>{@link cmp453.group12.classroom.TemporalCondition#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getTemporalCondition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='PositiveDuration'"
 * @generated
 */
public interface TemporalCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Duration Minutes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duration Minutes</em>' attribute.
	 * @see #setDurationMinutes(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getTemporalCondition_DurationMinutes()
	 * @model required="true"
	 * @generated
	 */
	int getDurationMinutes();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.TemporalCondition#getDurationMinutes <em>Duration Minutes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duration Minutes</em>' attribute.
	 * @see #getDurationMinutes()
	 * @generated
	 */
	void setDurationMinutes(int value);

	/**
	 * Returns the value of the '<em><b>Condition</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' containment reference.
	 * @see #setCondition(Condition)
	 * @see cmp453.group12.classroom.ClassroomPackage#getTemporalCondition_Condition()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Condition getCondition();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.TemporalCondition#getCondition <em>Condition</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' containment reference.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(Condition value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='durationMinutes &gt; 0'"
	 * @generated
	 */
	boolean PositiveDuration(DiagnosticChain diagnostics, Map<Object, Object> context);

} // TemporalCondition
