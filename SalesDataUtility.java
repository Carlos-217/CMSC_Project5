/*
 * Class: CMSC203 
 * Instructor: Professor Tanveer
 * Description: a class that calculates totals, averages, and highest/lowest values from a ragged 2D array of sales data
 * Due: 04/21/26
 * Platform/compiler: Eclipse 
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Carlos Zamora 
*/


package project5;

public class SalesDataUtility {
	
	//gets the total of all sales
	public static double getTotal(double[][] data) {
		
		double total = 0;
		
		
		for(int i = 0; i < data.length; i++) {
			
			for(int j = 0; j < data[i].length; j++) {
				total += data[i][j];
				
			}
		}
		
		return total;
	}
	
	//gets the average of all sales
	public static double getAverage(double[][] data) {
		
		double total = 0;
		int count = 0;
		
		for(int i = 0; i < data.length; i++) {
			
			for(int j = 0; j < data[i].length; j++) {
				total += data[i][j];
				count++;
				
			}
			
		}
		
		return total / count;
	}
	
	//gets the total of only rows
	public static double getRowTotal(double[][] data, int row) {
		
		double total = 0;
		
		for(int col = 0; col < data[row].length; col++) {
			total += data[row][col];
		}
		
		return total;
	}
	
	//gets the total of only columns
	public static double getColumnTotal(double[][] data, int col) {
		
		double total = 0;
		
		for(int row = 0; row < data.length; row++) {
			
			if(col < data[row].length) {
				total += data[row][col];
				
			}
			
		}
		
		return total;
	}
	
	//gets the highest sale in a row
	public static double getHighestInRow(double[][] data, int row) {
		
	    double highest = data[row][0];

	    for (int col = 0; col < data[row].length; col++) {
	    	
	        if (data[row][col] > highest) {
	        	
	            highest = data[row][col];
	        }
	        
	    }

	    return highest;
	}
	
	//gets the lowest sale in a row
	public static double getLowestInRow(double[][] data, int row) {
		
	    double lowest = data[row][0];

	    for (int col = 0; col < data[row].length; col++) {
	    	
	        if (data[row][col] < lowest) {
	            lowest = data[row][col];
	        }
	        
	    }

	    return lowest;
	}
	
	
	//gets the highest sale in all of the sales
	public static double getHighestInArray(double[][] data) {
		
	    double highest = data[0][0];

	    for (int row = 0; row < data.length; row++) {
	    	
	        for (int col = 0; col < data[row].length; col++) {

	            if (data[row][col] > highest) {
	            	
	                highest = data[row][col];
	            }
	            
	        }
	        
	    }

	    return highest;
	}
	
	//gets the lowest sale in all of the sales
	public static double getLowestInArray(double[][] data) {
		
	    double lowest = data[0][0];

	    for (int row = 0; row < data.length; row++) {
	    	
	        for (int col = 0; col < data[row].length; col++) {

	            if (data[row][col] < lowest) {
	            	
	                lowest = data[row][col];
	            }
	        }
	    }

	    return lowest;
	}
	
	
	
	
	
	
}
