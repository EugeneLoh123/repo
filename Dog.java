/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Dog is a circus animal. It implements Animal and Cloneable so a
 *              copy of a dog can be made with clone().
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
        System.out.println(name + " the dog runs around the ring.");
    }

    @Override
	//makeSound()
        //Student Code
    public void makeSound() {
        System.out.println(name + " says: Woof! Woof!");
    }

    @Override
	//getName()
        //Student Code
    public String getName() {
        return name;
    }

    @Override
	//getAge()
        //Student Code
    public int getAge() {
        return age;
    }

    /**
     * Gets the species (breed) of the dog.
     * @return the species
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Gets the color of the dog.
     * @return the color
     */
    public String getColor() {
        return color;
    }

    @Override
	//clone()
        //Student Code
    public Dog clone() {
        try {
            // all fields are a primitive or an immutable String, so a shallow copy is enough
            return (Dog) super.clone();
        } catch (CloneNotSupportedException e) {
            // cannot happen because Dog implements Cloneable
            throw new AssertionError("Dog should be cloneable", e);
        }
    }

    @Override
	//equals()
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality
        //Student Code
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Dog other = (Dog) obj;
        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    /**
     * Returns a hash code that matches equals().
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
	//toString()
    public String toString() {
        return String.format("Animal Type: Dog\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }

}
