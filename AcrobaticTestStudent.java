/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Acrobatic class.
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

public class AcrobaticTestStudent {

    private Acrobatic worker;

    @BeforeEach
    void setUp() {
        worker = new Acrobatic("Maria Lopez", 28, 5, "Tightrope Walker");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Maria Lopez", worker.getName());
        assertEquals(28, worker.getAge());
        assertEquals(5, worker.getYearsWorked());
        assertEquals("Tightrope Walker", worker.getJob());
    }

    @Test
    void testIsAPerson() {
        // Acrobatic must be usable anywhere a Person is expected
        Person person = worker;
        assertEquals("Maria Lopez", person.getName());
    }

    @Test
    void testToString() {
        String expected = "Name: Maria Lopez\nAge: 28\nYears Worked: 5\nJob: Tightrope Walker";
        assertEquals(expected, worker.toString());
    }

    @Test
    void testZeroYearsWorked() {
        // boundary case - a brand-new employee
        Acrobatic newHire = new Acrobatic("Sam Lee", 18, 0, "Juggler");
        assertEquals(0, newHire.getYearsWorked());
        assertEquals("Name: Sam Lee\nAge: 18\nYears Worked: 0\nJob: Juggler", newHire.toString());
    }
}
