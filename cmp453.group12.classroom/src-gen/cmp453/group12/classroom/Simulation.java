/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Simulation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.Simulation#getStartTime <em>Start Time</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Simulation#getDuration <em>Duration</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Simulation#getTimeInterval <em>Time Interval</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Simulation#getClassroom <em>Classroom</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getSimulation()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC15_PositiveSimulationParameters'"
 * @generated
 */
public interface Simulation extends EObject {
	/**
	 * Returns the value of the '<em><b>Start Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Time</em>' attribute.
	 * @see #setStartTime(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSimulation_StartTime()
	 * @model required="true"
	 * @generated
	 */
	int getStartTime();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Simulation#getStartTime <em>Start Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Time</em>' attribute.
	 * @see #getStartTime()
	 * @generated
	 */
	void setStartTime(int value);

	/**
	 * Returns the value of the '<em><b>Duration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duration</em>' attribute.
	 * @see #setDuration(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSimulation_Duration()
	 * @model required="true"
	 * @generated
	 */
	int getDuration();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Simulation#getDuration <em>Duration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duration</em>' attribute.
	 * @see #getDuration()
	 * @generated
	 */
	void setDuration(int value);

	/**
	 * Returns the value of the '<em><b>Time Interval</b></em>' attribute.
	 * The default value is <code>"5"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time Interval</em>' attribute.
	 * @see #setTimeInterval(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSimulation_TimeInterval()
	 * @model default="5" required="true"
	 * @generated
	 */
	int getTimeInterval();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Simulation#getTimeInterval <em>Time Interval</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time Interval</em>' attribute.
	 * @see #getTimeInterval()
	 * @generated
	 */
	void setTimeInterval(int value);

	/**
	 * Returns the value of the '<em><b>Classroom</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Classroom</em>' reference.
	 * @see #setClassroom(Classroom)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSimulation_Classroom()
	 * @model required="true"
	 * @generated
	 */
	Classroom getClassroom();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Simulation#getClassroom <em>Classroom</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Classroom</em>' reference.
	 * @see #getClassroom()
	 * @generated
	 */
	void setClassroom(Classroom value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='startTime &gt;= 0 and startTime &lt; 1440'"
	 * @generated
	 */
	boolean ValidStartTime(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='duration &gt; 0 and timeInterval &gt; 0'"
	 * @generated
	 */
	boolean DC15_PositiveSimulationParameters(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Simulation
