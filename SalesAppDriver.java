/*
 * Class: CMSC203 
 * Instructor: Professor Tanveer
 * Description: asks the user for file names, reads sales data using SalesFileIO, and generates a summary report using SalesDataUtility
 * Due: 04/21/26
 * Platform/compiler: Eclipse 
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Carlos Zamora 
*/

package project5;

import java.util.Scanner;
import java.io.IOException;

public class SalesAppDriver {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        try {
           
            System.out.print("Enter input file name: ");
            String inputFile = keyboard.nextLine();

            System.out.print("Enter output file name: ");
            String outputFile = keyboard.nextLine();

           
            double[][] data = SalesFileIO.readSalesData(inputFile);

           //prints info to console
            System.out.println("\nSUMMARY");
            System.out.println("Total: " + SalesDataUtility.getTotal(data));
            System.out.printf("Average: %.2f\n", SalesDataUtility.getAverage(data));
            System.out.println("Highest: " + SalesDataUtility.getHighestInArray(data));
            System.out.println("Lowest: " + SalesDataUtility.getLowestInArray(data));

           
            SalesFileIO.writeSummary(outputFile, data);

            System.out.println("\nReport written to: " + outputFile);

        } 
        //prints out error message if a problem occurs with the reading or writing file
       catch (IOException e) {
    	   System.out.println("Error in reading or writing to file.");
       }

        keyboard.close();
    }
}
