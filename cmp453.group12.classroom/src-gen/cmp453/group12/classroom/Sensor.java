/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.Sensor#getId <em>Id</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Sensor#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Sensor#getMeasurementInterval <em>Measurement Interval</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getSensor()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='PositiveMeasurementInterval'"
 * @generated
 */
public interface Sensor extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSensor_Id()
	 * @model required="true"
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Sensor#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.SensorType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see cmp453.group12.classroom.SensorType
	 * @see #setType(SensorType)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSensor_Type()
	 * @model required="true"
	 * @generated
	 */
	SensorType getType();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Sensor#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see cmp453.group12.classroom.SensorType
	 * @see #getType()
	 * @generated
	 */
	void setType(SensorType value);

	/**
	 * Returns the value of the '<em><b>Measurement Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Measurement Interval</em>' attribute.
	 * @see #setMeasurementInterval(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSensor_MeasurementInterval()
	 * @model required="true"
	 * @generated
	 */
	int getMeasurementInterval();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Sensor#getMeasurementInterval <em>Measurement Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Measurement Interval</em>' attribute.
	 * @see #getMeasurementInterval()
	 * @generated
	 */
	void setMeasurementInterval(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='id &lt;&gt; null and id.size() &gt; 0'"
	 * @generated
	 */
	boolean DC04_SensorIdNotEmpty(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='measurementInterval &gt; 0'"
	 * @generated
	 */
	boolean PositiveMeasurementInterval(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Sensor
