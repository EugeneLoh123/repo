/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: JUnit tests for the ManagementCompany class. It tests adding properties, the full-array case, total rent, the deep copy constructor, and toString().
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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * JUnit tests for the ManagementCompany class. Tests adding properties
 * (including the full-array case), total rent, the deep copy constructor, and
 * toString.
 *
 * @author Eugene Loh
 */
public class ManagementCompanyJUnitTestStudent {

	private ManagementCompany company;

	/**
	 * Creates a new, empty company before each test.
	 */
	@BeforeEach
	public void setUp() {
		company = new ManagementCompany("Campus Realty", "123-45-6789");
	}

	/**
	 * Tests that a new company has no properties and 0 total rent.
	 */
	@Test
	public void testEmptyCompany() {
		assertEquals(0, company.getPropertyCount());
		assertEquals(0.0, company.totalRent(), 0.001);
		assertEquals("Campus Realty", company.getName());
		assertEquals("123-45-6789", company.getTaxId());
	}

	/**
	 * Tests that addProperty returns the correct index and updates the count.
	 */
	@Test
	public void testAddProperty() {
		assertEquals(0, company.addProperty(new Property("Property-1", "Rockville", 3500.00, "Joe")));
		assertEquals(1, company.addProperty(new Property("Property-2", "Gaithersburg", 2500.00, "Mary")));
		assertEquals(2, company.getPropertyCount());
	}

	/**
	 * Tests that addProperty returns -1 when the array is full, and that a null
	 * property returns -2.
	 */
	@Test
	public void testAddPropertyFullAndNull() {
		for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
			assertEquals(i, company.addProperty(new Property("P" + i, "City", 1000.00, "Owner")));
		}
		assertTrue(company.isFull());
		assertEquals(-1, company.addProperty(new Property("Extra", "City", 2000.00, "Owner")));
		assertEquals(ManagementCompany.MAX_PROPERTIES, company.getPropertyCount());
		assertEquals(-2, company.addProperty(null));
	}

	/**
	 * Tests that totalRent adds up the rent of every property.
	 */
	@Test
	public void testTotalRent() {
		company.addProperty(new Property("Property-1", "Rockville", 3500.00, "Joe"));
		company.addProperty(new Property("Property-2", "Gaithersburg", 2500.00, "Mary"));
		assertEquals(6000.00, company.totalRent(), 0.001);
	}

	/**
	 * Tests that addProperty stores a copy, so changing the original property
	 * afterwards does not change the company.
	 */
	@Test
	public void testAddStoresCopy() {
		Property original = new Property("Property-1", "Rockville", 3500.00, "Joe");
		company.addProperty(original);
		original.setRentAmount(1.00);
		assertEquals(3500.00, company.totalRent(), 0.001);
		assertNull(company.getProperty(5));
	}

	/**
	 * Tests that the copy constructor makes a deep copy.
	 */
	@Test
	public void testCopyConstructor() {
		company.addProperty(new Property("Property-1", "Rockville", 3500.00, "Joe"));
		company.addProperty(new Property("Property-2", "Gaithersburg", 2500.00, "Mary"));

		ManagementCompany copy = new ManagementCompany(company);
		assertEquals(company.getName(), copy.getName());
		assertEquals(company.getTaxId(), copy.getTaxId());
		assertEquals(company.getPropertyCount(), copy.getPropertyCount());
		assertEquals(company.totalRent(), copy.totalRent(), 0.001);
		assertNotSame(company.getProperty(0), copy.getProperty(0));

		// Adding to the copy should not change the original
		copy.addProperty(new Property("Property-3", "Bethesda", 1000.00, "Sam"));
		assertEquals(2, company.getPropertyCount());
		assertEquals(3, copy.getPropertyCount());
	}

	/**
	 * Tests that toString matches the format shown in the assignment.
	 */
	@Test
	public void testToString() {
		company.addProperty(new Property("Property-1", "Rockville", 3500.00, "Joe"));
		company.addProperty(new Property("Property-2", "Gaithersburg", 2500.00, "Mary"));
		String expected = "Management Company: Campus Realty (Tax ID: 123-45-6789)\n" + "Properties:\n"
				+ "0: Property-1, Rockville, Rent: $3500.00, Owner: Joe\n"
				+ "1: Property-2, Gaithersburg, Rent: $2500.00, Owner: Mary\n" + "Total Rent: $6000.00";
		assertEquals(expected, company.toString());
	}
}
