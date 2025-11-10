import java.util.*;

public class NumberPyramidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int num = 1; // tracks the next number to print

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " "); // first number in the row is row number

            // print the next (i) numbers after row number
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println(); // move to next line
        }

        sc.close();
    }
}
