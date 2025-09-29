package CHAPTER1;
import java.util.Scanner;

public class PROGRAM24 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base of the triangle: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of the triangle: ");
        double height = sc.nextDouble();

        double area = 0.5 * base * height;
        System.out.printf("Area of Triangle: %.2f\n", area);

        sc.close();
    }
}
