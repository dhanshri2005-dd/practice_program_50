package CHAPTER1;
import java.util.Scanner;

public class PROGRAM38 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first side: ");
	        double side1 = sc.nextDouble();

	        System.out.print("Enter second side: ");
	        double side2 = sc.nextDouble();

	        System.out.print("Enter third side: ");
	        double side3 = sc.nextDouble();

	        double perimeter = side1 + side2 + side3;
	        System.out.printf("Perimeter of Scalene Triangle: %.2f\n", perimeter);

	        sc.close();
	    }
	}

