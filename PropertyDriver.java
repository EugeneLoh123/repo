/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: Contains main. It creates a ManagementCompany and shows a menu for adding properties, displaying all properties, 
 * and showing the total rent. It checks the user’s input, demonstrates the copy constructors, and prints the programmer’s name at the end.
 * Due: 11/8/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Eugene Loh
*/

import java.util.Scanner;

/**
 * Console driver for the Property Management application.
 *
 * @author Eugene Loh
 */
public class PropertyDriver {

	// Programmer name printed at the end of the output
	public static final String PROGRAMMER_NAME = "Eugene Loh";

	/**
	 * Main method. Creates the management company, then keeps showing the menu and
	 * doing what the user picks until the user chooses Exit.
	 *
	 * @param args not used
	 */
	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");
		int choice = 0;

		// Loop until the user picks 4 (Exit)
		while (choice != 4) {
			printMenu();
			choice = readChoice(keyboard);

			if (choice == 1) {
				addPropertyOption(keyboard, company);
			} else if (choice == 2) {
				System.out.println(company.toString());
			} else if (choice == 3) {
				System.out.printf("Total rent: $%.2f%n", company.totalRent());
			}
		}

		// Show the copy constructor working before the program ends
		copyDemo(company);

		System.out.println("Goodbye!");
		System.out.println("Programmer: " + PROGRAMMER_NAME);
		keyboard.close();
	}

	/**
	 * Prints the main menu.
	 */
	public static void printMenu() {
		System.out.println();
		System.out.println("====================================");
		System.out.println("Assignment 4: Property Manager");
		System.out.println("====================================");
		System.out.println("1 - Add Property");
		System.out.println("2 - Display All Properties");
		System.out.println("3 - Show Total Rent");
		System.out.println("4 - Exit");
	}

	/**
	 * Asks the user for a menu choice and keeps asking until a whole number from 1
	 * to 4 is entered.
	 *
	 * @param keyboard the Scanner to read input from
	 * @return the user's menu choice (1-4)
	 */
	public static int readChoice(Scanner keyboard) {
		int choice = 0;

		while (choice < 1 || choice > 4) {
			System.out.print("Enter choice (1-4): ");
			String input = keyboard.nextLine().trim();

			// Try to turn the input into a number
			try {
				choice = Integer.parseInt(input);
			} catch (NumberFormatException e) {
				choice = 0;
			}

			if (choice < 1 || choice > 4) {
				System.out.println("Invalid choice. Please enter a number from 1 to 4.");
			}
		}
		return choice;
	}

	/**
	 * Menu option 1. Reads the property information from the user, creates a
	 * Property object, and adds it to the company. Prints the index it was added
	 * at, or an error message if the company is already full.
	 *
	 * @param keyboard the Scanner to read input from
	 * @param company  the company to add the property to
	 */
	public static void addPropertyOption(Scanner keyboard, ManagementCompany company) {
		// Don't ask for the information if there is no room left
		if (company.isFull()) {
			System.out.println("Error: the company already has " + ManagementCompany.MAX_PROPERTIES
					+ " properties. No more can be added.");
			return;
		}

		System.out.print("Enter property name: ");
		String propertyName = keyboard.nextLine().trim();

		System.out.print("Enter city: ");
		String city = keyboard.nextLine().trim();

		double rent = readRent(keyboard);

		System.out.print("Enter owner name: ");
		String owner = keyboard.nextLine().trim();

		// Create the property and add it (the company stores its own copy)
		Property property = new Property(propertyName, city, rent, owner);
		int index = company.addProperty(property);

		if (index >= 0) {
			System.out.println("Property added at index " + index + ".");
		} else {
			System.out.println("Error: the property could not be added.");
		}
	}

	/**
	 * Asks the user for the monthly rent and keeps asking until a number that is 0
	 * or more is entered.
	 *
	 * @param keyboard the Scanner to read input from
	 * @return the rent amount entered
	 */
	public static double readRent(Scanner keyboard) {
		double rent = -1;

		while (rent < 0) {
			System.out.print("Enter monthly rent: ");
			String input = keyboard.nextLine().trim();

			// Try to turn the input into a number
			try {
				rent = Double.parseDouble(input);
			} catch (NumberFormatException e) {
				rent = -1;
			}

			if (rent < 0) {
				System.out.println("Invalid rent. Please enter a number that is 0 or more.");
			}
		}
		return rent;
	}

	/**
	 * Demonstrates the copy constructors. Makes a deep copy of the company, changes
	 * a copy of the first property, and shows that the original company was not
	 * affected.
	 *
	 * @param company the company to copy
	 */
	public static void copyDemo(ManagementCompany company) {
		// Make a deep copy of the company with the copy constructor
		ManagementCompany backup = new ManagementCompany(company);

		System.out.println();
		System.out.println("Copy constructor demo:");
		System.out.println(
				"Backup copy of " + backup.getName() + " made with " + backup.getPropertyCount() + " properties.");

		// Only show the property copy part if there is a property to copy
		if (company.getPropertyCount() > 0) {
			Property copy = new Property(company.getProperty(0));
			copy.setRentAmount(copy.getRentAmount() + 100);

			System.out.println("Changed copy:      " + copy);
			System.out.println("Original property: " + company.getProperty(0));
		}
		System.out.printf("Backup total rent: $%.2f%n", backup.totalRent());
	}
}
