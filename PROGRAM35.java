package CHAPTER1;
import java.util.Scanner;
public class PROGRAM35 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of the rhombus: ");
        double side = sc.nextDouble();

        double perimeter = 4 * side;
        System.out.printf("Perimeter of Rhombus: %.2f\n", perimeter);

        sc.close();
    }
}
