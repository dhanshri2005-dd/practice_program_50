package CHAPTER1;
import java.util.Scanner;

public class PROGRAM41 {

	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter the side length of the cube: ");
	        double side = input.nextDouble();

	        // Calculate the Lateral Surface Area (LSA)
	        double lateralSurfaceArea = 4 * (side * side);

	        System.out.println("The Lateral Surface Area of the cube is: " + lateralSurfaceArea);

	        input.close();
	    }
	}

