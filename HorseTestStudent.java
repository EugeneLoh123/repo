/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Horse class.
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

public class HorseTestStudent {

    private Horse animal;

    @BeforeEach
    void setUp() {
        animal = new Horse("Thunder", 7, "Arabian", "Black");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Thunder", animal.getName());
        assertEquals(7, animal.getAge());
        assertEquals("Arabian", animal.getSpecies());
        assertEquals("Black", animal.getColor());
    }

    @Test
    void testIsAnAnimal() {
        Animal a = animal;
        assertEquals("Thunder", a.getName());
        assertEquals(7, a.getAge());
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
        assertTrue(output.contains("Thunder"));
        assertEquals(2, output.trim().split("\\R").length); // one line each
    }

    @Test
    void testEqualsSameValues() {
        Horse same = new Horse("Thunder", 7, "Arabian", "Black");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal); // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Horse("Other", 7, "Arabian", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7+1, "Arabian", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7, "Other", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7, "Arabian", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Thunder");
        // a different animal type with the same values is not equal
        assertNotEquals(animal, new Dog("Thunder", 7, "Arabian", "Black"));
    }

    @Test
    void testToString() {
        String expected = "Animal Type: Horse\nName: Thunder\nAge: 7\nSpecies: Arabian\nColor: Black";
        assertEquals(expected, animal.toString());
    }
}
