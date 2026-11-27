/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: SalesFileIO is a file input/output helper class. It reads
 *              sales data from a text file into a ragged 2D array and writes
 *              a summary of the sales (totals, averages, highest and lowest
 *              values) to an output file.
 * Due: 11/27/2026
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Eugene Loh
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Reads sales data from a file and writes a sales summary to a file.
 *
 * @author Eugene Loh
 */
public class SalesFileIO {

    /**
     * Private constructor so this helper class is never instantiated.
     */
    private SalesFileIO() {
    }

    /**
     * Reads sales data from a text file into a ragged 2D array.
     * Each non-blank line is one row (department). The line is split on
     * spaces and each token is converted to a double. The file is read twice:
     * the first pass counts the rows, and the second pass fills them in, so
     * each row is made exactly as long as its line.
     *
     * @param filename the name of the input file
     * @return a ragged 2D array of the sales data
     * @throws FileNotFoundException if the file cannot be found
     * @throws NumberFormatException if a value in the file is not a number
     */
    public static double[][] readSalesData(String filename) throws FileNotFoundException {
        File file = new File(filename);

        //First pass: count the non-blank lines
        int rowCount = 0;
        Scanner counter = new Scanner(file);
        while (counter.hasNextLine()) {
            if (!counter.nextLine().trim().isEmpty()) {
                rowCount++;
            }
        }
        counter.close();

        double[][] data = new double[rowCount][];

        //Second pass: build each row with its own length
        Scanner input = new Scanner(file);
        int row = 0;
        while (input.hasNextLine() && row < rowCount) {
            String line = input.nextLine().trim();

            //Skip blank lines
            if (line.isEmpty()) {
                continue;
            }

            String[] tokens = line.split("\\s+");
            data[row] = new double[tokens.length];
            for (int col = 0; col < tokens.length; col++) {
                data[row][col] = Double.parseDouble(tokens[col]);
            }
            row++;
        }
        input.close();

        return data;
    }

    /**
     * Writes a summary of the sales data to an output file. The summary has
     * the total, average, highest and lowest sale, then the total, highest and
     * lowest of each row, and the total of each column.
     *
     * @param filename the name of the output file
     * @param data     the ragged 2D array of sales
     * @throws IOException if the file cannot be created or written
     */
    public static void writeSummary(String filename, double[][] data) throws IOException {
        PrintWriter output = new PrintWriter(filename);

        output.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        output.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));

        //Highest and lowest only make sense if there is data
        if (SalesDataUtility.getMaxColumns(data) > 0) {
            output.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
            output.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));
        }
        output.println();

        //Row (department) results
        for (int row = 0; row < data.length; row++) {
            output.printf("Row %d total: %.2f%n", row, SalesDataUtility.getRowTotal(data, row));
        }
        output.println();

        for (int row = 0; row < data.length; row++) {
            output.printf("Row %d highest: %.2f   lowest: %.2f%n", row,
                    SalesDataUtility.getHighestInRow(data, row),
                    SalesDataUtility.getLowestInRow(data, row));
        }
        output.println();

        //Column (day) results, up to the longest row
        int maxCols = SalesDataUtility.getMaxColumns(data);
        for (int col = 0; col < maxCols; col++) {
            output.printf("Column %d total: %.2f%n", col, SalesDataUtility.getColumnTotal(data, col));
        }
        output.println();

        output.println("Programmer: Eugene Loh");
        output.close();
    }
}
