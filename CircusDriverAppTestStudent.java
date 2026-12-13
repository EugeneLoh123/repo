/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the CircusDriverApp class.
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

public class CircusDriverAppTestStudent {

    // helper - runs main() with the given keyboard input and returns the printed output
    private String runApp(String input) {
        java.io.InputStream originalIn = System.in;
        java.io.PrintStream originalOut = System.out;
        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
        try {
            System.setIn(new java.io.ByteArrayInputStream(input.getBytes()));
            System.setOut(new java.io.PrintStream(buffer));
            CircusDriverApp.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return buffer.toString();
    }

    @Test
    void testCalculateBatchTotalNoDiscounts() {
        // Saturday, adult, lower level, 3 tickets at $50
        assertEquals(150.0, CircusDriverApp.calculateBatchTotal(50, 0, 0, 1.0, 0, 3), 0.001);
    }

    @Test
    void testCalculateBatchTotalAllDiscounts() {
        // weekday 10% + child 10% + upper level 5% = 25% off $100
        assertEquals(75.0, CircusDriverApp.calculateBatchTotal(100, 0.10, 0.10, 1.0, 0.05, 1), 0.001);
    }

    @Test
    void testCalculateBatchTotalTLevel() {
        // T-level doubles the price, senior 5% off: 100 * 2 * 0.95 * 2 tickets
        assertEquals(380.0, CircusDriverApp.calculateBatchTotal(100, 0, 0.05, 2.0, 0, 2), 0.001);
    }

    @Test
    void testExitPrintsGoodbyeAndName() {
        String output = runApp("11\n");
        assertTrue(output.contains("Goodbye"));
        assertTrue(output.contains("Programmer: Eugene Loh"));
    }

    @Test
    void testInvalidMenuInput() {
        // letters, then an out-of-range number, then exit
        String output = runApp("abc\n99\n11\n");
        assertTrue(output.contains(CustomInputMismatchException.DEFAULT_MESSAGE));
        assertTrue(output.contains("Invalid option"));
        assertTrue(output.contains("Goodbye"));
    }

    @Test
    void testAddAndDisplayAnimal() {
        String output = runApp("1\n2\nThunder\n7\nArabian\nBlack\n5\n11\n");
        assertTrue(output.contains("Animal added successfully"));
        assertTrue(output.contains("Animal Type: Horse"));
        assertTrue(output.contains("Name: Thunder"));
    }

    @Test
    void testAddAnimalBadAge() {
        // "old" is not a number, so the age is asked again
        String output = runApp("1\n4\nNala\nold\n5\nPanthera leo\nTan\n5\n11\n");
        assertTrue(output.contains(CustomInputMismatchException.DEFAULT_MESSAGE));
        assertTrue(output.contains("Age: 5"));
    }

    @Test
    void testAddAndDisplayPerson() {
        String output = runApp("2\n2\nBen Cruz\n25\n3\nJuggler\n6\n11\n");
        assertTrue(output.contains("Person added successfully"));
        assertTrue(output.contains("Job: Juggler"));
    }

    @Test
    void testAddAndDisplayBuilding() {
        String output = runApp("3\n2\nBlue\n20\n10\n7\n11\n");
        assertTrue(output.contains("Building added successfully"));
        assertTrue(output.contains("Building Type: Ticketing Office"));
    }

    @Test
    void testSortAndSearchFromMenu() {
        String input = "1\n1\nZed\n9\nPug\nTan\n"
                + "1\n3\nAmy\n2\nFinch\nRed\n"
                + "9\n5\n10\nzed\n11\n";
        String output = runApp(input);
        assertTrue(output.contains("Animals sorted by name."));
        // after sorting by name, Amy is listed before Zed
        assertTrue(output.indexOf("Name: Amy") < output.lastIndexOf("Name: Zed"));
        assertTrue(output.contains("Animal found"));
    }

    @Test
    void testTicketsMultipleGroups() {
        // $100: Monday child lower x2 = 160, then Saturday adult T-level x1 = 200
        String input = "4\n100\n1\n1\n1\n2\ny\n6\n3\n2\n1\nn\n11\n";
        String output = runApp(input);
        assertTrue(output.contains("2 child ticket(s) for MONDAY"));
        assertTrue(output.contains("1 adult ticket(s) for SATURDAY"));
        assertTrue(output.contains("Final Total Amount: $360.00"));
    }

    @Test
    void testTicketsInvalidChoices() {
        // bad day (9), bad customer (7), bad seat (5) are each rejected, then a valid group
        String input = "4\n80\n9\n7\n7\n7\n1\n5\n7\n4\n3\n1\nn\n11\n";
        String output = runApp(input);
        assertTrue(output.contains("Invalid choice. Please select a valid day."));
        assertTrue(output.contains("Invalid customer type"));
        assertTrue(output.contains("Invalid seat location"));
        // Sunday senior upper level: 80 * (1 - 0.05 - 0.05) = 72
        assertTrue(output.contains("Final Total Amount: $72.00"));
    }
}
