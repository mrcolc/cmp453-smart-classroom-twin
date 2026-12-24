/**
 */
package cmp453.group12.classroom;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>State Variable</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see cmp453.group12.classroom.ClassroomPackage#getStateVariable()
 * @model
 * @generated
 */
public enum StateVariable implements Enumerator {
	/**
	 * The '<em><b>OCCUPANCY</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCCUPANCY_VALUE
	 * @generated
	 * @ordered
	 */
	OCCUPANCY(0, "OCCUPANCY", "OCCUPANCY"),

	/**
	 * The '<em><b>TEMPERATURE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TEMPERATURE_VALUE
	 * @generated
	 * @ordered
	 */
	TEMPERATURE(1, "TEMPERATURE", "TEMPERATURE"),

	/**
	 * The '<em><b>ILLUMINANCE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ILLUMINANCE_VALUE
	 * @generated
	 * @ordered
	 */
	ILLUMINANCE(2, "ILLUMINANCE", "ILLUMINANCE"),

	/**
	 * The '<em><b>OCCUPANCY PERCENTAGE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCCUPANCY_PERCENTAGE_VALUE
	 * @generated
	 * @ordered
	 */
	OCCUPANCY_PERCENTAGE(3, "OCCUPANCY_PERCENTAGE", "OCCUPANCY_PERCENTAGE");

	/**
	 * The '<em><b>OCCUPANCY</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCCUPANCY
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OCCUPANCY_VALUE = 0;

	/**
	 * The '<em><b>TEMPERATURE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TEMPERATURE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TEMPERATURE_VALUE = 1;

	/**
	 * The '<em><b>ILLUMINANCE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ILLUMINANCE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ILLUMINANCE_VALUE = 2;

	/**
	 * The '<em><b>OCCUPANCY PERCENTAGE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCCUPANCY_PERCENTAGE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OCCUPANCY_PERCENTAGE_VALUE = 3;

	/**
	 * An array of all the '<em><b>State Variable</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final StateVariable[] VALUES_ARRAY = new StateVariable[] { OCCUPANCY, TEMPERATURE, ILLUMINANCE,
			OCCUPANCY_PERCENTAGE, };

	/**
	 * A public read-only list of all the '<em><b>State Variable</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<StateVariable> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>State Variable</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StateVariable get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			StateVariable result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>State Variable</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StateVariable getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			StateVariable result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>State Variable</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static StateVariable get(int value) {
		switch (value) {
		case OCCUPANCY_VALUE:
			return OCCUPANCY;
		case TEMPERATURE_VALUE:
			return TEMPERATURE;
		case ILLUMINANCE_VALUE:
			return ILLUMINANCE;
		case OCCUPANCY_PERCENTAGE_VALUE:
			return OCCUPANCY_PERCENTAGE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private StateVariable(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
		return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
		return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}

} //StateVariable
