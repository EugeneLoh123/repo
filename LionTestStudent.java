/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Lion class.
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

public class LionTestStudent {

    private Lion animal;

    @BeforeEach
    void setUp() {
        animal = new Lion("Nala", 5, "Panthera leo", "Tan");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Nala", animal.getName());
        assertEquals(5, animal.getAge());
        assertEquals("Panthera leo", animal.getSpecies());
        assertEquals("Tan", animal.getColor());
    }

    @Test
    void testIsAnAnimal() {
        Animal a = animal;
        assertEquals("Nala", a.getName());
        assertEquals(5, a.getAge());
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
        assertTrue(output.contains("Nala"));
        assertEquals(2, output.trim().split("\\R").length); // one line each
    }

    @Test
    void testEqualsSameValues() {
        Lion same = new Lion("Nala", 5, "Panthera leo", "Tan");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal); // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Lion("Other", 5, "Panthera leo", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5+1, "Panthera leo", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5, "Other", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5, "Panthera leo", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Nala");
        // a different animal type with the same values is not equal
        assertNotEquals(animal, new Bird("Nala", 5, "Panthera leo", "Tan"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Lion\nName: Nala\nAge: 5\nSpecies: Panthera leo\nColor: Tan";
        assertEquals(expected, animal.toString());
    }
}
