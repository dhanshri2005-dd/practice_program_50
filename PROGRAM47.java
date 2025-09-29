package CHAPTER1;
import java.util.Scanner;

public class PROGRAM47 {



	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter the total runs scored: ");
	        int totalRuns = input.nextInt();

	        System.out.print("Enter the number of times dismissed (innings played - not out): ");
	        int dismissals = input.nextInt();

	        // Handle the case where dismissals are zero to avoid division by zero error
	        if (dismissals == 0) {
	            System.out.println("Cannot calculate batting average: Number of dismissals is zero.");
	        } else {
	            // Calculate batting average as a double to maintain precision
	            double battingAverage = (double) totalRuns / dismissals;
	            System.out.printf("The batting average is: %.3f%n", battingAverage);
	        }

	        input.close();
	    }
	}
