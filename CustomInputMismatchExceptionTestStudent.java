/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the CustomInputMismatchException class.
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

import java.util.InputMismatchException;

public class CustomInputMismatchExceptionTestStudent {

    @Test
    void testDefaultMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException();
        assertEquals(CustomInputMismatchException.DEFAULT_MESSAGE, e.getMessage());
    }

    @Test
    void testCustomMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException("Numbers only!");
        assertEquals("Numbers only!", e.getMessage());
    }

    @Test
    void testIsAnInputMismatchException() {
        // it can be caught as the normal InputMismatchException
        assertThrows(InputMismatchException.class, () -> {
            throw new CustomInputMismatchException();
        });
    }
}
