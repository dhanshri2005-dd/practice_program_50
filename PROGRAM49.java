package CHAPTER1;

public class PROGRAM49 {



    public static void main(String[] args) {
        int start = 1; // Starting number of the series
        int end = 10;  // Ending number of the series

        System.out.println("Numbers in Ascending Order:");
        // Loop for ascending order
        for (int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // New line for better formatting

        System.out.println("\nNumbers in Descending Order:");
        // Loop for descending order
        for (int i = end; i >= start; i--) {
            System.out.print(i + " ");
        }
        System.out.println(); // New line for better formatting
    }
}
