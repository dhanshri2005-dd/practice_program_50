package CHAPTER1;
import java.util.Scanner;
public class PROGRAM36 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first base: ");
        double base1 = sc.nextDouble();

        System.out.print("Enter second base: ");
        double base2 = sc.nextDouble();

        System.out.print("Enter first side: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side: ");
        double side2 = sc.nextDouble();

        double perimeter = base1 + base2 + side1 + side2;
        System.out.printf("Perimeter of Trapezium: %.2f\n", perimeter);

        sc.close();
    }
}
