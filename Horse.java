/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Horse is a circus animal that implements the Animal interface.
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

public class Horse implements Animal {

	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
        System.out.println(name + " the horse gallops around the arena.");
    }

    @Override
	//makeSound()
        //Student Code
    public void makeSound() {
        System.out.println(name + " says: Neigh!");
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
     * Gets the species (breed) of the horse.
     * @return the species
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Gets the color of the horse.
     * @return the color
     */
    public String getColor() {
        return color;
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
        Horse other = (Horse) obj;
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
        //Student Code
    public String toString() {
        return String.format("Animal Type: Horse\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }


}
