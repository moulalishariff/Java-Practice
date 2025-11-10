import java.util.*;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long num = sc.nextLong();  // using long to handle big numbers

        int[] freq = new int[10];  // array to store frequency of digits 0–9

        while (num > 0) {
            int digit = (int)(num % 10);  // get last digit
            freq[digit]++;                // increment count
            num /= 10;                    // remove last digit
        }

        System.out.println("\nDigit Frequencies:");
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                System.out.println("Digit " + i + ": " + freq[i] + " time" + (freq[i] > 1 ? "s" : ""));
            }
        }

        sc.close();
    }
}
