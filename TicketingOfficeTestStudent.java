/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the TicketingOffice class.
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

public class TicketingOfficeTestStudent {

    private TicketingOffice building;

    @BeforeEach
    void setUp() {
        building = new TicketingOffice("Purple", 40.5, 25.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Purple", building.getColor());
        assertEquals(40.5, building.getLength(), 0.001);
        assertEquals(25.0, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
    }

    @Test
    void testIsABuilding() {
        Building b = building;
        assertEquals("Ticketing Office", b.getBuildingType());
    }

    @Test
    void testSetSize() {
        building.setSize(60.0, 30.0);
        assertEquals(60.0, building.getLength(), 0.001);
        assertEquals(30.0, building.getWidth(), 0.001);
    }

    @Test
    void testSetSizeSmallValues() {
        // boundary case - a very small building
        building.setSize(0.5, 0.25);
        assertEquals(0.5, building.getLength(), 0.001);
        assertEquals(0.25, building.getWidth(), 0.001);
    }

    @Test
    void testSetColorAndType() {
        building.setColor("Orange");
        building.setBuildingType("Storage");
        assertEquals("Orange", building.getColor());
        assertEquals("Storage", building.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "Building Type: Ticketing Office\nColor: Purple\nLength: 40.50\nWidth: 25.00";
        assertEquals(expected, building.toString());
    }

    @Test
    void testToStringAfterChanges() {
        building.setSize(10, 5);
        building.setColor("Gray");
        assertEquals("Building Type: Ticketing Office\nColor: Gray\nLength: 10.00\nWidth: 5.00", building.toString());
    }
}
