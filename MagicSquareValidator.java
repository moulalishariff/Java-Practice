import java.util.*;

public class MagicSquareValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of matrix (n): ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Step 1: Find the sum of the first row (reference sum)
        int magicSum = 0;
        for (int j = 0; j < n; j++) {
            magicSum += matrix[0][j];
        }

        boolean isMagic = true;

        // Step 2: Check sum of all rows
        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != magicSum) {
                isMagic = false;
                break;
            }
        }

        // Step 3: Check sum of all columns
        if (isMagic) {
            for (int j = 0; j < n; j++) {
                int colSum = 0;
                for (int i = 0; i < n; i++) {
                    colSum += matrix[i][j];
                }
                if (colSum != magicSum) {
                    isMagic = false;
                    break;
                }
            }
        }

        // Step 4: Check diagonals
        if (isMagic) {
            int diag1 = 0, diag2 = 0;
            for (int i = 0; i < n; i++) {
                diag1 += matrix[i][i];
                diag2 += matrix[i][n - i - 1];
            }
            if (diag1 != magicSum || diag2 != magicSum) {
                isMagic = false;
            }
        }

        // Step 5: Final Output
        if (isMagic)
            System.out.println("✅ The matrix is a Magic Square!");
        else
            System.out.println("❌ The matrix is NOT a Magic Square.");

        sc.close();
    }
}
