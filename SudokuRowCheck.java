import java.util.*;

public class SudokuRowCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] row = new int[9];
        System.out.println("Enter 9 numbers (1–9) for the Sudoku row:");
        for (int i = 0; i < 9; i++) {
            row[i] = sc.nextInt();
        }

        boolean isValid = true;
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            int num = row[i];

            // Check if the number is between 1 and 9
            if (num < 1 || num > 9) {
                isValid = false;
                break;
            }
            set.add(row[i]);
        }

        if (isValid && set.size() == 9)
            System.out.println("✅ Valid Sudoku row (contains all digits 1–9 without repetition)");
        else
            System.out.println("❌ Invalid Sudoku row (missing or repeated digits)");

        sc.close();
    }
}
