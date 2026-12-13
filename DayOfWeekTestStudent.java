/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the DayOfWeek class.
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

public class DayOfWeekTestStudent {

    @Test
    void testSevenDays() {
        assertEquals(7, DayOfWeek.values().length);
        assertEquals(DayOfWeek.MONDAY, DayOfWeek.values()[0]);
        assertEquals(DayOfWeek.SUNDAY, DayOfWeek.values()[6]);
    }

    @Test
    void testWeekdayDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.0001);
    }

    @Test
    void testWeekendDiscounts() {
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.0001);
    }

    @Test
    void testValueOf() {
        assertEquals(DayOfWeek.FRIDAY, DayOfWeek.valueOf("FRIDAY"));
        assertThrows(IllegalArgumentException.class, () -> DayOfWeek.valueOf("FUNDAY"));
    }
}
