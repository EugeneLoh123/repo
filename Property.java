/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: Represents a single rental property. It stores the property name, city, monthly rent, and owner. 
 * It has a default, a parameterized, and a copy constructor, getters and setters for every field, and a toString() method.
 * Due: 11/8/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Eugene Loh
*/

/**
 * Represents one rental property managed by a ManagementCompany.
 *
 * @author Eugene Loh
 */
public class Property {

	// Fields for the property (all private for encapsulation)
	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;

	/**
	 * Default constructor. Creates a property with empty strings for the name, city
	 * and owner, and a rent amount of 0.
	 */
	public Property() {
		propertyName = "";
		city = "";
		rentAmount = 0.0;
		owner = "";
	}

	/**
	 * Parameterized constructor. Creates a property using the values passed in.
	 *
	 * @param propertyName the name of the property
	 * @param city         the city the property is located in
	 * @param rentAmount   the monthly rent amount
	 * @param owner        the name of the owner
	 */
	public Property(String propertyName, String city, double rentAmount, String owner) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
	}

	/**
	 * Copy constructor. Creates a new property that has the same field values as
	 * the property passed in. The new object is separate from the original, so
	 * changing one will not change the other. (Strings are immutable, so copying
	 * the references is safe.)
	 *
	 * @param otherProperty the property to copy
	 */
	public Property(Property otherProperty) {
		this.propertyName = otherProperty.propertyName;
		this.city = otherProperty.city;
		this.rentAmount = otherProperty.rentAmount;
		this.owner = otherProperty.owner;
	}

	/**
	 * Returns the name of the property.
	 *
	 * @return the property name
	 */
	public String getPropertyName() {
		return propertyName;
	}

	/**
	 * Sets the name of the property.
	 *
	 * @param propertyName the new property name
	 */
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	/**
	 * Returns the city the property is located in.
	 *
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * Sets the city the property is located in.
	 *
	 * @param city the new city
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * Returns the monthly rent amount of the property.
	 *
	 * @return the rent amount
	 */
	public double getRentAmount() {
		return rentAmount;
	}

	/**
	 * Sets the monthly rent amount of the property.
	 *
	 * @param rentAmount the new rent amount
	 */
	public void setRentAmount(double rentAmount) {
		this.rentAmount = rentAmount;
	}

	/**
	 * Returns the name of the owner of the property.
	 *
	 * @return the owner name
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * Sets the name of the owner of the property.
	 *
	 * @param owner the new owner name
	 */
	public void setOwner(String owner) {
		this.owner = owner;
	}

	/**
	 * Returns the property information as one line, in the format: propertyName,
	 * city, Rent: $rentAmount, Owner: owner Example: Property-1, Rockville, Rent:
	 * $3500.00, Owner: Joe
	 *
	 * @return a string describing the property
	 */
	@Override
	public String toString() {
		return propertyName + ", " + city + ", Rent: $" + String.format("%.2f", rentAmount) + ", Owner: " + owner;
	}
}
