package CHAPTER1;
import java.util.Scanner;

public class PROGRAM48 {

	    public static void main(String[] args) {
	        char operator;
	        Double number1, number2, result;

	        // Create an object of Scanner class to take user input
	        Scanner input = new Scanner(System.in);

	        // Ask users to enter the desired operator
	        System.out.println("Choose an operator: +, -, *, or /");
	        operator = input.next().charAt(0); // Read the first character of the input

	        // Ask users to enter numbers
	        System.out.println("Enter first number:");
	        number1 = input.nextDouble();

	        System.out.println("Enter second number:");
	        number2 = input.nextDouble();

	        // Use a switch statement to perform the operation based on the operator
	        switch (operator) {
	            // Performs addition
	            case '+':
	                result = number1 + number2;
	                System.out.println(number1 + " + " + number2 + " = " + result);
	                break;

	            // Performs subtraction
	            case '-':
	                result = number1 - number2;
	                System.out.println(number1 + " - " + number2 + " = " + result);
	                break;

	            // Performs multiplication
	            case '*':
	                result = number1 * number2;
	                System.out.println(number1 + " * " + number2 + " = " + result);
	                break;

	            // Performs division
	            case '/':
	                if (number2 != 0) { // Prevent division by zero
	                    result = number1 / number2;
	                    System.out.println(number1 + " / " + number2 + " = " + result);
	                } else {
	                    System.out.println("Error: Division by zero is not allowed.");
	                }
	                break;

	            // Default case for invalid operator
	            default:
	                System.out.println("Invalid operator! Please choose +, -, *, or /.");
	                break;
	        }

	        input.close(); // Close the scanner object
	    }
	}
