/**
 */
package cmp453.group12.classroom;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>HVAC</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.HVAC#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getHVAC()
 * @model
 * @generated
 */
public interface HVAC extends Equipment {
	/**
	 * Returns the value of the '<em><b>Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.HVACMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mode</em>' attribute.
	 * @see cmp453.group12.classroom.HVACMode
	 * @see #setMode(HVACMode)
	 * @see cmp453.group12.classroom.ClassroomPackage#getHVAC_Mode()
	 * @model required="true"
	 * @generated
	 */
	HVACMode getMode();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.HVAC#getMode <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mode</em>' attribute.
	 * @see cmp453.group12.classroom.HVACMode
	 * @see #getMode()
	 * @generated
	 */
	void setMode(HVACMode value);

} // HVAC
