/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: SalesDataUtility is a static utility class that works with a
 *              ragged 2D array of sales data (each row is a department and
 *              each column is a day). It calculates totals, averages, row and
 *              column totals, and the highest and lowest values.
 * Due: 11/27/2026
 * Platform/compiler: Eclipse IDE 
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Eugene Loh
 */

/**
 * Static utility methods for processing a ragged 2D array of sales data.
 *
 * @author Eugene Loh
 */
public class SalesDataUtility {

    /**
     * Private constructor so this utility class is never instantiated.
     */
    private SalesDataUtility() {
    }

    /**
     * Returns the total of all values in the ragged 2D array.
     * Loops through every row and every column in that row and adds them up.
     *
     * @param data the ragged 2D array of sales
     * @return the sum of all the values in the array
     */
    public static double getTotal(double[][] data) {
        double total = 0.0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                total += data[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the average of all values in the ragged 2D array.
     * Divides the total by the number of values (not the number of rows),
     * since each row can be a different length. Returns 0 if there are no values.
     *
     * @param data the ragged 2D array of sales
     * @return the average of all the values, or 0.0 if the array is empty
     */
    public static double getAverage(double[][] data) {
        int count = 0;

        //Count how many values are in the whole array
        for (int row = 0; row < data.length; row++) {
            count += data[row].length;
        }

        //Avoid dividing by zero
        if (count == 0) {
            return 0.0;
        }
        return getTotal(data) / count;
    }

    /**
     * Returns the total of one row (one department) in the array.
     *
     * @param data the ragged 2D array of sales
     * @param row  the index of the row to total
     * @return the sum of the values in that row
     */
    public static double getRowTotal(double[][] data, int row) {
        double total = 0.0;

        for (int col = 0; col < data[row].length; col++) {
            total += data[row][col];
        }
        return total;
    }

    /**
     * Returns the total of one column (one day) in the array.
     * Since the array is ragged, rows that do not have that column are skipped.
     *
     * @param data the ragged 2D array of sales
     * @param col  the index of the column to total
     * @return the sum of the values in that column
     */
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0.0;

        for (int row = 0; row < data.length; row++) {
            //Skip rows that are too short to have this column
            if (col < data[row].length) {
                total += data[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the highest value in one row of the array.
     *
     * @param data the ragged 2D array of sales
     * @param row  the index of the row to search
     * @return the highest value in that row
     */
    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];

        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] > highest) {
                highest = data[row][col];
            }
        }
        return highest;
    }

    /**
     * Returns the lowest value in one row of the array.
     *
     * @param data the ragged 2D array of sales
     * @param row  the index of the row to search
     * @return the lowest value in that row
     */
    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];

        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] < lowest) {
                lowest = data[row][col];
            }
        }
        return lowest;
    }

    /**
     * Returns the highest value in the whole array.
     * Uses nested loops to check every value in every row.
     *
     * @param data the ragged 2D array of sales
     * @return the highest value in the array
     */
    public static double getHighestInArray(double[][] data) {
        double highest = -Double.MAX_VALUE;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] > highest) {
                    highest = data[row][col];
                }
            }
        }
        return highest;
    }

    /**
     * Returns the lowest value in the whole array.
     * Uses nested loops to check every value in every row.
     *
     * @param data the ragged 2D array of sales
     * @return the lowest value in the array
     */
    public static double getLowestInArray(double[][] data) {
        double lowest = Double.MAX_VALUE;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] < lowest) {
                    lowest = data[row][col];
                }
            }
        }
        return lowest;
    }

    /**
     * Returns the length of the longest row, which is the number of columns
     * needed when totaling every column of a ragged array.
     *
     * @param data the ragged 2D array of sales
     * @return the length of the longest row
     */
    public static int getMaxColumns(double[][] data) {
        int maxCols = 0;

        for (int row = 0; row < data.length; row++) {
            if (data[row].length > maxCols) {
                maxCols = data[row].length;
            }
        }
        return maxCols;
    }
}
