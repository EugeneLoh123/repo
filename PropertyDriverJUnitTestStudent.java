/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: JUnit tests for the PropertyDriver class. It tests reading the menu choice and the rent amount, and adding a property from user input, including when the company is full.
 * Due: 11/8/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Eugene Loh
*/

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for the PropertyDriver class. Uses a Scanner made from a String
 * so the input methods can be tested without typing at the keyboard.
 *
 * @author Eugene Loh
 */
public class PropertyDriverJUnitTestStudent {

	/**
	 * Tests that readChoice skips bad input and returns a valid choice.
	 */
	@Test
	public void testReadChoice() {
		Scanner input = new Scanner("abc\n7\n2\n");
		assertEquals(2, PropertyDriver.readChoice(input));
	}

	/**
	 * Tests that readRent skips bad and negative input and returns the rent.
	 */
	@Test
	public void testReadRent() {
		Scanner input = new Scanner("hello\n-50\n3500\n");
		assertEquals(3500.00, PropertyDriver.readRent(input), 0.001);
	}

	/**
	 * Tests that addPropertyOption reads the info and adds it to the company.
	 */
	@Test
	public void testAddPropertyOption() {
		ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");
		Scanner input = new Scanner("Property-1\nRockville\n3500\nJoe\n");
		PropertyDriver.addPropertyOption(input, company);

		assertEquals(1, company.getPropertyCount());
		assertEquals("Property-1, Rockville, Rent: $3500.00, Owner: Joe", company.getProperty(0).toString());
	}

	/**
	 * Tests that addPropertyOption does not add anything when the company is full.
	 */
	@Test
	public void testAddPropertyOptionWhenFull() {
		ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");
		for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
			company.addProperty(new Property("P" + i, "City", 1000.00, "Owner"));
		}
		Scanner input = new Scanner("Extra\nCity\n2000\nOwner\n");
		PropertyDriver.addPropertyOption(input, company);

		assertEquals(ManagementCompany.MAX_PROPERTIES, company.getPropertyCount());
		assertEquals(5000.00, company.totalRent(), 0.001);
	}
}
