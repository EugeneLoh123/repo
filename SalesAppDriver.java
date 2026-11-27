/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: SalesAppDriver is the console driver for the Store Sales Data
 *              Processor. It asks the user for the input and output file
 *              names, reads the sales data, displays the results using
 *              SalesDataUtility, and writes a summary file using SalesFileIO.
 * Due: 11/27/2026
 * Platform/compiler: Eclipse IDE 
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Eugene Loh
 */

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Console driver that reads sales data, shows the results, and saves a summary.
 *
 * @author Eugene Loh
 */
public class SalesAppDriver {

    /**
     * Main method. Prompts for the input and output file names, reads the
     * data into a ragged 2D array, prints the totals and statistics to the
     * console, and writes the summary to the output file. Errors such as a
     * missing file or a bad number are caught and reported to the user.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Store Sales Data Processor");
        System.out.print("Enter the input file name (e.g. salesdata.txt): ");
        String inFile = keyboard.nextLine().trim();

        System.out.print("Enter the output file name (e.g. sales_summary.txt): ");
        String outFile = keyboard.nextLine().trim();

        try {
            double[][] data = SalesFileIO.readSalesData(inFile);
            System.out.println("\nData loaded from " + inFile + "\n");

            //Display the data, one department per line
            for (int row = 0; row < data.length; row++) {
                System.out.print("Department " + row + ":");
                for (int col = 0; col < data[row].length; col++) {
                    System.out.printf(" %.2f", data[row][col]);
                }
                System.out.println();
            }
            System.out.println();

            //Display the overall results
            System.out.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
            System.out.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));
            if (SalesDataUtility.getMaxColumns(data) > 0) {
                System.out.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
                System.out.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));
            }
            System.out.println();

            //Display the row results
            for (int row = 0; row < data.length; row++) {
                System.out.printf("Row %d total: %.2f   highest: %.2f   lowest: %.2f%n", row,
                        SalesDataUtility.getRowTotal(data, row),
                        SalesDataUtility.getHighestInRow(data, row),
                        SalesDataUtility.getLowestInRow(data, row));
            }
            System.out.println();

            //Display the column results
            int maxCols = SalesDataUtility.getMaxColumns(data);
            for (int col = 0; col < maxCols; col++) {
                System.out.printf("Column %d total: %.2f%n", col, SalesDataUtility.getColumnTotal(data, col));
            }

            //Write the summary file
            SalesFileIO.writeSummary(outFile, data);
            System.out.println("\nSummary written to " + outFile);

        } catch (FileNotFoundException ex) {
            System.out.println("ERROR: Input file not found: " + inFile);
        } catch (NumberFormatException ex) {
            System.out.println("ERROR: Invalid number in data file.");
        } catch (IOException ex) {
            System.out.println("ERROR writing summary: " + ex.getMessage());
        }

        keyboard.close();
        System.out.println("\nProgrammer: Eugene Loh");
    }
}
