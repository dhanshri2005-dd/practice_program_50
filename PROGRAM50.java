package CHAPTER1;
import java.util.Scanner;

public class PROGRAM50 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in); // Create a Scanner object for input

	        System.out.print("Enter a string: "); // Prompt the user to enter a string
	        String originalString = scanner.nextLine(); // Read the entered string

	        // Create a StringBuilder object with the original string
	        StringBuilder stringBuilder = new StringBuilder(originalString);

	        // Reverse the StringBuilder
	        stringBuilder.reverse();

	        // Convert the reversed StringBuilder back to a String
	        String reversedString = stringBuilder.toString();

	        System.out.println("Original String: " + originalString); // Display the original string
	        System.out.println("Reversed String: " + reversedString); // Display the reversed string

	        scanner.close(); // Close the scanner to release resources
	    }
	}
