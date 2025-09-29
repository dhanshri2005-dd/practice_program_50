package CHAPTER1;
import java.util.Scanner;

public class PROGRAM42 {

	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter the radius of the cylinder: ");
	        double radius = input.nextDouble();

	        System.out.print("Enter the height of the cylinder: ");
	        double height = input.nextDouble();

	        // Calculate Curved Surface Area (CSA)
	        // Formula: 2 * pi * radius * height
	        double curvedSurfaceArea = 2 * Math.PI * radius * height;

	        // Calculate Total Surface Area (TSA)
	        // Formula: 2 * pi * radius * (radius + height)
	        double totalSurfaceArea = 2 * Math.PI * radius * (radius + height);

	        System.out.println("Curved Surface Area of Cylinder: " + curvedSurfaceArea);
	        System.out.println("Total Surface Area of Cylinder: " + totalSurfaceArea);

	        input.close(); // Close the scanner to prevent resource leaks
	    }
	}
