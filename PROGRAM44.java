package CHAPTER1;
import java.util.Scanner;

public class PROGRAM44 {

	    public static void main(String[] args) {
	        // Create a Scanner object to read input from the console
	        Scanner inputScanner = new Scanner(System.in);

	        System.out.print("Enter a non-negative integer to calculate its factorial: ");
	        int number = inputScanner.nextInt(); // Read the integer entered by the user

	        // Handle negative input as factorial is not defined for negative numbers
	        if (number < 0) {
	            System.out.println("Factorial is not defined for negative numbers.");
	        } else {
	            long factorial = 1; // Use long to handle potentially large factorial values

	            // Calculate the factorial using a for loop
	            for (int i = 1; i <= number; i++) {
	                factorial *= i; // Multiply factorial by the current number in the loop
	            }

	            // Print the result
	            System.out.println("The factorial of " + number + " is: " + factorial);
	        }

	        inputScanner.close(); // Close the scanner to release system resources
	    }
	}
