/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Dog class.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DogTestStudent {

    private Dog animal;

    @BeforeEach
    void setUp() {
        animal = new Dog("Rex", 4, "Beagle", "White");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Rex", animal.getName());
        assertEquals(4, animal.getAge());
        assertEquals("Beagle", animal.getSpecies());
        assertEquals("White", animal.getColor());
    }

    @Test
    void testIsAnAnimal() {
        Animal a = animal;
        assertEquals("Rex", a.getName());
        assertEquals(4, a.getAge());
    }

    @Test
    void testMoveAndMakeSound() {
        java.io.PrintStream originalOut = System.out;
        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
        try {
            System.setOut(new java.io.PrintStream(buffer));
            animal.move();
            animal.makeSound();
        } finally {
            System.setOut(originalOut);
        }
        String output = buffer.toString();
        assertTrue(output.contains("Rex"));
        assertEquals(2, output.trim().split("\\R").length); // one line each
    }

    @Test
    void testEqualsSameValues() {
        Dog same = new Dog("Rex", 4, "Beagle", "White");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal); // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Dog("Other", 4, "Beagle", "White"));
        assertNotEquals(animal, new Dog("Rex", 4+1, "Beagle", "White"));
        assertNotEquals(animal, new Dog("Rex", 4, "Other", "White"));
        assertNotEquals(animal, new Dog("Rex", 4, "Beagle", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Rex");
        // a different animal type with the same values is not equal
        assertNotEquals(animal, new Horse("Rex", 4, "Beagle", "White"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Dog\nName: Rex\nAge: 4\nSpecies: Beagle\nColor: White";
        assertEquals(expected, animal.toString());
    }

    @Test
    void testClone() {
        Dog copy = animal.clone();
        assertNotSame(animal, copy);  // a different object
        assertEquals(animal, copy);   // with the same values
        assertEquals("Rex", copy.getName());
    }
}
