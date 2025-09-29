package CHAPTER1;
import java.util.Scanner;
public class PROGRAM28 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of first diagonal: ");
        double d1 = sc.nextDouble();

        System.out.print("Enter length of second diagonal: ");
        double d2 = sc.nextDouble();

        double area = (d1 * d2) / 2;
        System.out.printf("Area of Rhombus: %.2f\n", area);

        sc.close();
    }
}