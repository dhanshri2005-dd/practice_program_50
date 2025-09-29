package CHAPTER1;
import java.util.Scanner;

public class PROGRAM37 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter length of first pair of equal sides: ");
	        double side1 = sc.nextDouble();

	        System.out.print("Enter length of second pair of equal sides: ");
	        double side2 = sc.nextDouble();

	        double perimeter = 2 * (side1 + side2);
	        System.out.printf("Perimeter of Kite: %.2f\n", perimeter);

	        sc.close();
	    }
	}

