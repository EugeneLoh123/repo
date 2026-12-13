/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Custom exception thrown when the user types something that is not
 *              a valid whole number where the program expects one.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import java.util.InputMismatchException;

// Custom exception class for input mismatches
// Student Code
public class CustomInputMismatchException extends InputMismatchException {

    private static final long serialVersionUID = 1L;

    /** Default message used when no message is given */
    public static final String DEFAULT_MESSAGE = "Invalid input. Please enter a whole number.";

    /**
     * Creates the exception with the default message.
     */
    public CustomInputMismatchException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Creates the exception with a custom message.
     * @param message the error message to show the user
     */
    public CustomInputMismatchException(String message) {
        super(message);
    }
}
