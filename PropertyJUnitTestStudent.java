/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: JUnit tests for the Property class. It tests the constructors (including the copy constructor), the setters, and toString().
 * Due: 11/8/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Eugene Loh
*/

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * JUnit tests for the Property class. Tests the default, parameterized and copy
 * constructors, the setters, and toString.
 *
 * @author Eugene Loh
 */
public class PropertyJUnitTestStudent {

	private Property property;

	/**
	 * Creates a new Property before each test so the tests do not affect each
	 * other.
	 */
	@BeforeEach
	public void setUp() {
		property = new Property("Property-1", "Rockville", 3500.00, "Joe");
	}

	/**
	 * Tests that the default constructor sets empty values and 0 rent.
	 */
	@Test
	public void testDefaultConstructor() {
		Property empty = new Property();
		assertEquals("", empty.getPropertyName());
		assertEquals("", empty.getCity());
		assertEquals(0.0, empty.getRentAmount(), 0.001);
		assertEquals("", empty.getOwner());
	}

	/**
	 * Tests that the parameterized constructor sets every field.
	 */
	@Test
	public void testParameterizedConstructor() {
		assertEquals("Property-1", property.getPropertyName());
		assertEquals("Rockville", property.getCity());
		assertEquals(3500.00, property.getRentAmount(), 0.001);
		assertEquals("Joe", property.getOwner());
	}

	/**
	 * Tests that the copy constructor copies every field into a new object.
	 */
	@Test
	public void testCopyConstructor() {
		Property copy = new Property(property);
		assertNotSame(property, copy);
		assertEquals(property.getPropertyName(), copy.getPropertyName());
		assertEquals(property.getCity(), copy.getCity());
		assertEquals(property.getRentAmount(), copy.getRentAmount(), 0.001);
		assertEquals(property.getOwner(), copy.getOwner());
	}

	/**
	 * Tests that changing the copy does not change the original property.
	 */
	@Test
	public void testCopyIsIndependent() {
		Property copy = new Property(property);
		copy.setRentAmount(9999.00);
		copy.setOwner("Mary");
		assertEquals(3500.00, property.getRentAmount(), 0.001);
		assertEquals("Joe", property.getOwner());
	}

	/**
	 * Tests all of the setters.
	 */
	@Test
	public void testSetters() {
		property.setPropertyName("Property-2");
		property.setCity("Gaithersburg");
		property.setRentAmount(2500.00);
		property.setOwner("Mary");
		assertEquals("Property-2", property.getPropertyName());
		assertEquals("Gaithersburg", property.getCity());
		assertEquals(2500.00, property.getRentAmount(), 0.001);
		assertEquals("Mary", property.getOwner());
	}

	/**
	 * Tests that toString returns the expected format.
	 */
	@Test
	public void testToString() {
		assertEquals("Property-1, Rockville, Rent: $3500.00, Owner: Joe", property.toString());
	}
}
