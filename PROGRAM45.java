package CHAPTER1;
import java.util.Scanner;

public class PROGRAM45 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter electricity units consumed: ");
	        int unitsConsumed = scanner.nextInt();

	        double billAmount = 0;

	        if (unitsConsumed <= 100) {
	            billAmount = unitsConsumed * 2.15; // Rate for first 100 units
	        } else if (unitsConsumed <= 300) {
	            billAmount = (100 * 2.15) + ((unitsConsumed - 100) * 2.50); // Rate for next 200 units
	        } else {
	            billAmount = (100 * 2.15) + (200 * 2.50) + ((unitsConsumed - 300) * 4.00); // Rate for units above 300
	        }

	        
	        if (billAmount > 500) {
	            billAmount += billAmount * 0.10; // 10% surcharge
	        }

	        System.out.println("Units Consumed: " + unitsConsumed);
	        System.out.printf("Total Electricity Bill: %.2f%n", billAmount); // Format to 2 decimal places

	        scanner.close();
	    }
	}