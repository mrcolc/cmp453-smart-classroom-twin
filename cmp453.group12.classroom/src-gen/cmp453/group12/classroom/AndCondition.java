/**
 */
package cmp453.group12.classroom;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>And Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.AndCondition#getLeft <em>Left</em>}</li>
 *   <li>{@link cmp453.group12.classroom.AndCondition#getRight <em>Right</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getAndCondition()
 * @model
 * @generated
 */
public interface AndCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Left</em>' containment reference.
	 * @see #setLeft(Condition)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAndCondition_Left()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Condition getLeft();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.AndCondition#getLeft <em>Left</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Left</em>' containment reference.
	 * @see #getLeft()
	 * @generated
	 */
	void setLeft(Condition value);

	/**
	 * Returns the value of the '<em><b>Right</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Right</em>' containment reference.
	 * @see #setRight(Condition)
	 * @see cmp453.group12.classroom.ClassroomPackage#getAndCondition_Right()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Condition getRight();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.AndCondition#getRight <em>Right</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Right</em>' containment reference.
	 * @see #getRight()
	 * @generated
	 */
	void setRight(Condition value);

} // AndCondition
