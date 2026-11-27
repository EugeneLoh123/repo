/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: JUnit test class for SalesDataUtility. It tests every static
 *              utility method using two known ragged arrays, including
 *              negative values and columns that only some rows have.
 * Due: 11/27/2026
 * Platform/compiler: Eclipse IDE 
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Eugene Loh
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Student JUnit tests for the SalesDataUtility class.
 *
 * @author Eugene Loh
 */
public class SalesDataUtilityJUnitStudentTest {

    private double[][] sales;
    private double[][] mixed;

    /**
     * Sets up the test arrays before each test.
     * sales is the data from salesdata.txt; mixed has a single-value row
     * and a negative value (a refund).
     */
    @BeforeEach
    public void setUp() {
        sales = new double[][] {
            {100.50, 200.75, 150.00},
            {80.00, 90.00},
            {220.10, 130.50, 300.00, 50.25}
        };

        mixed = new double[][] {
            {10.0, -5.0, 30.0, 20.0},
            {7.5},
            {15.0, 25.0}
        };
    }

    /**
     * Tests getTotal on both arrays.
     */
    @Test
    public void testGetTotal() {
        assertEquals(1322.10, SalesDataUtility.getTotal(sales), 0.001);
        assertEquals(102.5, SalesDataUtility.getTotal(mixed), 0.001);
    }

    /**
     * Tests getAverage, which divides by the number of values (9 and 7).
     */
    @Test
    public void testGetAverage() {
        assertEquals(146.90, SalesDataUtility.getAverage(sales), 0.001);
        assertEquals(102.5 / 7, SalesDataUtility.getAverage(mixed), 0.001);
    }

    /**
     * Tests getRowTotal for every row, including a row with one value.
     */
    @Test
    public void testGetRowTotal() {
        assertEquals(451.25, SalesDataUtility.getRowTotal(sales, 0), 0.001);
        assertEquals(170.00, SalesDataUtility.getRowTotal(sales, 1), 0.001);
        assertEquals(700.85, SalesDataUtility.getRowTotal(sales, 2), 0.001);
        assertEquals(7.5, SalesDataUtility.getRowTotal(mixed, 1), 0.001);
    }

    /**
     * Tests getColumnTotal, making sure rows without the column are skipped.
     */
    @Test
    public void testGetColumnTotalRagged() {
        assertEquals(400.60, SalesDataUtility.getColumnTotal(sales, 0), 0.001); // all 3 rows
        assertEquals(421.25, SalesDataUtility.getColumnTotal(sales, 1), 0.001); // all 3 rows
        assertEquals(450.00, SalesDataUtility.getColumnTotal(sales, 2), 0.001); // rows 0 and 2
        assertEquals(50.25, SalesDataUtility.getColumnTotal(sales, 3), 0.001);  // row 2 only
        assertEquals(20.0, SalesDataUtility.getColumnTotal(mixed, 1), 0.001);   // -5 + 25
    }

    /**
     * Tests getHighestInRow, including a negative value and a one-value row.
     */
    @Test
    public void testGetHighestInRow() {
        assertEquals(200.75, SalesDataUtility.getHighestInRow(sales, 0), 0.001);
        assertEquals(90.00, SalesDataUtility.getHighestInRow(sales, 1), 0.001);
        assertEquals(300.00, SalesDataUtility.getHighestInRow(sales, 2), 0.001);
        assertEquals(30.0, SalesDataUtility.getHighestInRow(mixed, 0), 0.001);
        assertEquals(7.5, SalesDataUtility.getHighestInRow(mixed, 1), 0.001);
    }

    /**
     * Tests getLowestInRow, including a negative value and a one-value row.
     */
    @Test
    public void testGetLowestInRow() {
        assertEquals(100.50, SalesDataUtility.getLowestInRow(sales, 0), 0.001);
        assertEquals(80.00, SalesDataUtility.getLowestInRow(sales, 1), 0.001);
        assertEquals(50.25, SalesDataUtility.getLowestInRow(sales, 2), 0.001);
        assertEquals(-5.0, SalesDataUtility.getLowestInRow(mixed, 0), 0.001);
        assertEquals(7.5, SalesDataUtility.getLowestInRow(mixed, 1), 0.001);
    }

    /**
     * Tests getHighestInArray and getLowestInArray on both arrays.
     */
    @Test
    public void testHighestLowestArray() {
        assertEquals(300.00, SalesDataUtility.getHighestInArray(sales), 0.001);
        assertEquals(50.25, SalesDataUtility.getLowestInArray(sales), 0.001);
        assertEquals(30.0, SalesDataUtility.getHighestInArray(mixed), 0.001);
        assertEquals(-5.0, SalesDataUtility.getLowestInArray(mixed), 0.001);
    }
}
