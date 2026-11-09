/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: Represents a company that manages up to 5 properties, kept in an array of Property objects. 
 * This is aggregation, because the company “has-a” Property array. It can add properties, 
 * return -1 when the array is full, add up the total rent, and display all its properties. Its copy constructor makes a deep copy.
 * Due: 11/8/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Eugene Loh
*/

/**
 * A management company that holds an array of up to MAX_PROPERTIES properties.
 *
 * @author Eugene Loh
 */
public class ManagementCompany {

	// Maximum number of properties the company can hold
	public static final int MAX_PROPERTIES = 5;

	// Error codes returned by addProperty
	public static final int ERROR_FULL = -1;
	public static final int ERROR_NULL = -2;

	// Fields for the company (all private for encapsulation)
	private String name;
	private String taxId;
	private Property[] properties;
	private int propertyCount;

	/**
	 * Parameterized constructor. Creates a company with the given name and tax ID,
	 * and an empty array that can hold MAX_PROPERTIES properties.
	 *
	 * @param name  the name of the company
	 * @param taxId the company's tax ID
	 */
	public ManagementCompany(String name, String taxId) {
		this.name = name;
		this.taxId = taxId;
		properties = new Property[MAX_PROPERTIES];
		propertyCount = 0;
	}

	/**
	 * Copy constructor. Creates a deep copy of another company. A new array is
	 * made, and every property in the other company is copied with the Property
	 * copy constructor, so the two companies do not share any Property objects.
	 *
	 * @param otherCompany the company to copy
	 */
	public ManagementCompany(ManagementCompany otherCompany) {
		this.name = otherCompany.name;
		this.taxId = otherCompany.taxId;
		this.properties = new Property[MAX_PROPERTIES];
		this.propertyCount = otherCompany.propertyCount;

		// Copy each property into the new array (deep copy)
		for (int i = 0; i < otherCompany.propertyCount; i++) {
			this.properties[i] = new Property(otherCompany.properties[i]);
		}
	}

	/**
	 * Adds a copy of the given property to the next open spot in the array. A copy
	 * is stored so that changes made to the original property outside the company
	 * do not change the company's data.
	 *
	 * @param p the property to add
	 * @return the index the property was added at, ERROR_FULL (-1) if the array is
	 *         already full, or ERROR_NULL (-2) if p is null
	 */
	public int addProperty(Property p) {
		// Check for a null property
		if (p == null) {
			return ERROR_NULL;
		}

		// Check if the array is full
		if (propertyCount >= MAX_PROPERTIES) {
			return ERROR_FULL;
		}

		// Store a copy of the property and move the count up
		properties[propertyCount] = new Property(p);
		propertyCount++;
		return propertyCount - 1;
	}

	/**
	 * Adds up the rent amounts of all the properties in the company.
	 *
	 * @return the total rent of all properties
	 */
	public double totalRent() {
		double total = 0.0;

		// Only loop through the spots that have a property in them
		for (int i = 0; i < propertyCount; i++) {
			total += properties[i].getRentAmount();
		}
		return total;
	}

	/**
	 * Returns how many properties are currently in the company.
	 *
	 * @return the number of properties
	 */
	public int getPropertyCount() {
		return propertyCount;
	}

	/**
	 * Returns a copy of the property at the given index, so the property stored in
	 * the array cannot be changed from outside the class.
	 *
	 * @param index the index of the property
	 * @return a copy of the property, or null if the index is not valid
	 */
	public Property getProperty(int index) {
		if (index < 0 || index >= propertyCount) {
			return null;
		}
		return new Property(properties[index]);
	}

	/**
	 * Returns the name of the company.
	 *
	 * @return the company name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Returns the tax ID of the company.
	 *
	 * @return the tax ID
	 */
	public String getTaxId() {
		return taxId;
	}

	/**
	 * Checks if the company has reached MAX_PROPERTIES properties.
	 *
	 * @return true if no more properties can be added, false otherwise
	 */
	public boolean isFull() {
		return propertyCount >= MAX_PROPERTIES;
	}

	/**
	 * Returns a summary of the company and all of its properties, in the format:
	 * Management Company: name (Tax ID: taxId) Properties: 0: property info 1:
	 * property info Total Rent: $total
	 *
	 * @return a string describing the company and its properties
	 */
	@Override
	public String toString() {
		String result = "Management Company: " + name + " (Tax ID: " + taxId + ")\n";
		result += "Properties:\n";

		// Show a message if there are no properties yet
		if (propertyCount == 0) {
			result += "(no properties)\n";
		}

		// Add each property on its own line with its index
		for (int i = 0; i < propertyCount; i++) {
			result += i + ": " + properties[i].toString() + "\n";
		}

		result += "Total Rent: $" + String.format("%.2f", totalRent());
		return result;
	}
}
