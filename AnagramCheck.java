import java.util.*;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Convert both strings to lowercase (ignore case)
        str1 = str1.replaceAll("\\s","").toLowerCase();
        str2 = str2.replaceAll("\\s","").toLowerCase();

        // If lengths differ, cannot be anagrams
        if (str1.length() != str2.length()) {
            System.out.println("Strings are NOT anagrams.");
        } else {
            // Convert to char arrays and sort
            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            // Compare sorted arrays
            if (Arrays.equals(arr1, arr2))
                System.out.println("Strings are Anagrams.");
            else
                System.out.println("Strings are NOT Anagrams.");
        }

        sc.close();
    }
}
;