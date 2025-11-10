import java.util.*;

public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            // Print leading spaces for alignment
            for (int space = 0; space < n - i - 1; space++) {
                System.out.print(" ");
            }

            int num = 1; // first number in each row is always 1
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                // Compute next number in row using nCr formula relation
                num = num * (i - j) / (j + 1);
            }
            System.out.println();
        }

        sc.close();
    }
}
