import java.util.*;

public class SpiralMatrixGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (size of matrix): ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];
        int num = 1;  // starting number
        int top = 0, bottom = n - 1, left = 0, right = n - 1;

        while (num <= n * n) {
            // Move → left to right
            for (int i = left; i <= right && num <= n * n; i++)
                matrix[top][i] = num++;
            top++;

            // Move ↓ top to bottom
            for (int i = top; i <= bottom && num <= n * n; i++)
                matrix[i][right] = num++;
            right--;

            // Move ← right to left
            for (int i = right; i >= left && num <= n * n; i--)
                matrix[bottom][i] = num++;
            bottom--;

            // Move ↑ bottom to top
            for (int i = bottom; i >= top && num <= n * n; i--)
                matrix[i][left] = num++;
            left++;
        }

        // Print the spiral matrix
        System.out.println("\nSpiral Matrix (" + n + " x " + n + "):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }
}
