package CHAPTER1;
import java.util.Scanner;
public class PROGRAM29 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of the equilateral triangle: ");
        double side = sc.nextDouble();

        double area = (Math.sqrt(3) / 4) * side * side;
        System.out.printf("Area of Equilateral Triangle: %.2f\n", area);

        sc.close();
    }
}