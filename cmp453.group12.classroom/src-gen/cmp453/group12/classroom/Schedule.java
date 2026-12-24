/**
 */
package cmp453.group12.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Schedule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group12.classroom.Schedule#getDay <em>Day</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Schedule#getStartTime <em>Start Time</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Schedule#getEndTime <em>End Time</em>}</li>
 *   <li>{@link cmp453.group12.classroom.Schedule#getCourse <em>Course</em>}</li>
 * </ul>
 *
 * @see cmp453.group12.classroom.ClassroomPackage#getSchedule()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DC08_ScheduleValidity'"
 * @generated
 */
public interface Schedule extends EObject {
	/**
	 * Returns the value of the '<em><b>Day</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group12.classroom.DayOfWeek}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Day</em>' attribute.
	 * @see cmp453.group12.classroom.DayOfWeek
	 * @see #setDay(DayOfWeek)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSchedule_Day()
	 * @model required="true"
	 * @generated
	 */
	DayOfWeek getDay();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Schedule#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Day</em>' attribute.
	 * @see cmp453.group12.classroom.DayOfWeek
	 * @see #getDay()
	 * @generated
	 */
	void setDay(DayOfWeek value);

	/**
	 * Returns the value of the '<em><b>Start Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Time</em>' attribute.
	 * @see #setStartTime(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSchedule_StartTime()
	 * @model required="true"
	 * @generated
	 */
	int getStartTime();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Schedule#getStartTime <em>Start Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Time</em>' attribute.
	 * @see #getStartTime()
	 * @generated
	 */
	void setStartTime(int value);

	/**
	 * Returns the value of the '<em><b>End Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End Time</em>' attribute.
	 * @see #setEndTime(int)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSchedule_EndTime()
	 * @model required="true"
	 * @generated
	 */
	int getEndTime();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Schedule#getEndTime <em>End Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End Time</em>' attribute.
	 * @see #getEndTime()
	 * @generated
	 */
	void setEndTime(int value);

	/**
	 * Returns the value of the '<em><b>Course</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Course</em>' reference.
	 * @see #setCourse(Course)
	 * @see cmp453.group12.classroom.ClassroomPackage#getSchedule_Course()
	 * @model required="true"
	 * @generated
	 */
	Course getCourse();

	/**
	 * Sets the value of the '{@link cmp453.group12.classroom.Schedule#getCourse <em>Course</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Course</em>' reference.
	 * @see #getCourse()
	 * @generated
	 */
	void setCourse(Course value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='startTime &gt;= 0 and endTime &lt;= 1440 and startTime &lt; endTime'"
	 * @generated
	 */
	boolean DC08_ScheduleValidity(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Schedule
