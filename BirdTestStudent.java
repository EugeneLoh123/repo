/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Bird class.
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

public class BirdTestStudent {

    private Bird animal;

    @BeforeEach
    void setUp() {
        animal = new Bird("Polly", 3, "Parrot", "Green");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Polly", animal.getName());
        assertEquals(3, animal.getAge());
        assertEquals("Parrot", animal.getSpecies());
        assertEquals("Green", animal.getColor());
    }

    @Test
    void testIsAnAnimal() {
        Animal a = animal;
        assertEquals("Polly", a.getName());
        assertEquals(3, a.getAge());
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
        assertTrue(output.contains("Polly"));
        assertEquals(2, output.trim().split("\\R").length); // one line each
    }

    @Test
    void testEqualsSameValues() {
        Bird same = new Bird("Polly", 3, "Parrot", "Green");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal); // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Bird("Other", 3, "Parrot", "Green"));
        assertNotEquals(animal, new Bird("Polly", 3+1, "Parrot", "Green"));
        assertNotEquals(animal, new Bird("Polly", 3, "Other", "Green"));
        assertNotEquals(animal, new Bird("Polly", 3, "Parrot", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Polly");
        // a different animal type with the same values is not equal
        assertNotEquals(animal, new Lion("Polly", 3, "Parrot", "Green"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Bird\nName: Polly\nAge: 3\nSpecies: Parrot\nColor: Green";
        assertEquals(expected, animal.toString());
    }
}
