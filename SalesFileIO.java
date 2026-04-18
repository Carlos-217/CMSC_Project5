/*
 * Class: CMSC203 
 * Instructor: Professor Tanveer
 * Description: reads sales data from a text file into a ragged array and writes a summary to an output file.
 * Due: 04/21/26
 * Platform/compiler: Eclipse 
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Carlos Zamora 
*/


package project5;

import java.io.*;
import java.util.*;

public class SalesFileIO {

 //reads from salesdata.txt
    public static double[][] readSalesData(String filename) throws IOException {

        List<double[]> rows = new ArrayList<>();

        Scanner input = new Scanner(new File(filename));

        while (input.hasNextLine()) {

            String line = input.nextLine();

            if (line.isEmpty()) {
            	
            	continue;
            }
            	

            String[] tokens = line.split(" +");

            double[] row = new double[tokens.length];

            for (int i = 0; i < tokens.length; i++) {
            	
                row[i] = Double.parseDouble(tokens[i]);
            }

            rows.add(row);
        }

        input.close();

        return rows.toArray(new double[rows.size()][]);
    }

  //Writes summary to output file
    public static void writeSummary(String filename, double[][] data) throws IOException {

        PrintWriter output = new PrintWriter(new FileWriter(filename));

        output.println("SALES SUMMARY REPORT");
        output.println("=====================================");

        // Overall calculations
        output.println("Total Sales: " + SalesDataUtility.getTotal(data));
        output.println("Average Sales: " + SalesDataUtility.getAverage(data));
        output.println("Highest Sale: " + SalesDataUtility.getHighestInArray(data));
        output.println("Lowest Sale: " + SalesDataUtility.getLowestInArray(data));

        output.println();
        output.println("Row Totals:");

        
        
        for (int i = 0; i < data.length; i++) {
        	
            output.println("Row " + i + ": " + SalesDataUtility.getRowTotal(data, i));
        }

        output.println();
        output.println("Column Totals:");

        // find max columns 
        int maxCols = 0;
        
        for (double[] row : data) {
        	
            if (row.length > maxCols) {
            	
                maxCols = row.length;
            }
            
        }

        for (int col = 0; col < maxCols; col++) {
        	
            output.println("Col " + col + ": " + SalesDataUtility.getColumnTotal(data, col));
            
        }

        output.close();
    }
}
