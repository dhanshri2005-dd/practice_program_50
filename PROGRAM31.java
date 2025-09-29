package CHAPTER1;
import java.util.Scanner;
public class PROGRAM31 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of the equilateral triangle: ");
        double side = sc.nextDouble();

        double perimeter = 3 * side;
        System.out.printf("Perimeter of Equilateral Triangle: %.2f\n", perimeter);

        sc.close();
    }
}
