import java.util.*;

public class DecimalBinaryConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose an option:");
        System.out.println("1. Convert Decimal to Binary");
        System.out.println("2. Convert Binary to Decimal");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter a decimal number: ");
                int decimal = sc.nextInt();
                System.out.println("Binary: " + decimalToBinary(decimal));
                break;

            case 2:
                System.out.print("Enter a binary number: ");
                int binary = sc.nextInt();
                System.out.println("Decimal: " + binaryToDecimal(binary));
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }

    // 🔹 Convert Decimal → Binary
    public static String decimalToBinary(int num) {
        String binary = "";
        while (num > 0) {
            int remainder = num % 2;
            binary = remainder + binary; // prepend remainder
            num /= 2;
        }
        return binary.isEmpty() ? "0" : binary;
    }

    // 🔹 Convert Binary → Decimal
    public static int binaryToDecimal(int bin) {
        int decimal = 0, power = 0;

        while (bin > 0) {
            int digit = bin % 10;   // take last binary digit
            decimal += digit * Math.pow(2, power);
            power++;
            bin /= 10;
        }

        return decimal;
    }
}
