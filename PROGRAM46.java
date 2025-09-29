package CHAPTER1;
import java.util.Scanner;

public class PROGRAM46 {


	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	     
	        System.out.print("Enter the original product price: ");
	        double originalPrice = scanner.nextDouble();

	    
	        System.out.print("Enter the discount percentage (e.g., 10 for 10%): ");
	        double discountPercentage = scanner.nextDouble();

	        // Calculate the discount amount
	        double discountAmount = originalPrice * (discountPercentage / 100);

	 
	        double finalPrice = originalPrice - discountAmount;

	        // Display the results
	        System.out.println("\n--- Discount Details ---");
	        System.out.println("Original Price: $" + String.format("%.2f", originalPrice));
	        System.out.println("Discount Percentage: " + String.format("%.2f", discountPercentage) + "%");
	        System.out.println("Discount Amount: $" + String.format("%.2f", discountAmount));
	        System.out.println("Final Price after Discount: $" + String.format("%.2f", finalPrice));

	        scanner.close();
	    }
	}