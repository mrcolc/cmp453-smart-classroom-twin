/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Comparison Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.ComparisonCondition#getVariable <em>Variable</em>}</li>
 *   <li>{@link cmp453.group12.classroom.ComparisonCondition#getOperator <em>Operator</em>}</li>
 *   <li>{@link cmp453.group12.classroom.ComparisonCondition#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getComparisonCondition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NonNegativeIlluminanceThreshold'"
 * @generated
 */
public interface ComparisonCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Variable</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.StateVariable}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Variable</em>' attribute.
	 * @see cmp453.group12.classroom.StateVariable
	 * @see #setVariable(StateVariable)
	 * @see cmp453.group12.classroom.ClassroomPackage#getComparisonCondition_Variable()
	 * @model required="true"
	 * @generated
	 */
	StateVariable getVariable();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.ComparisonCondition#getVariable <em>Variable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Variable</em>' attribute.
	 * @see cmp453.group12.classroom.StateVariable
	 * @see #getVariable()
	 * @generated
	 */
	void setVariable(StateVariable value);

	/**
	 * Returns the value of the '<em><b>Operator</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.ComparisonOperator}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operator</em>' attribute.
	 * @see cmp453.group12.classroom.ComparisonOperator
	 * @see #setOperator(ComparisonOperator)
	 * @see cmp453.group12.classroom.ClassroomPackage#getComparisonCondition_Operator()
	 * @model required="true"
	 * @generated
	 */
	ComparisonOperator getOperator();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.ComparisonCondition#getOperator <em>Operator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operator</em>' attribute.
	 * @see cmp453.group12.classroom.ComparisonOperator
	 * @see #getOperator()
	 * @generated
	 */
	void setOperator(ComparisonOperator value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(double)
	 * @see cmp453.group12.classroom.ClassroomPackage#getComparisonCondition_Value()
	 * @model required="true"
	 * @generated
	 */
	double getValue();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.ComparisonCondition#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(double value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='variable = StateVariable::OCCUPANCY_PERCENTAGE implies (value &gt;= 0 and value &lt;= 100)'"
	 * @generated
	 */
	boolean ValidPercentageThreshold(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='variable = StateVariable::OCCUPANCY implies value &gt;= 0'"
	 * @generated
	 */
	boolean NonNegativeOccupancyThreshold(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='variable = StateVariable::ILLUMINANCE implies value &gt;= 0'"
	 * @generated
	 */
	boolean NonNegativeIlluminanceThreshold(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ComparisonCondition
