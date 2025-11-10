import java.util.*;

public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();

        // Split sentence into words
        String[] words = s.split("\\s+");  // splits by spaces

        String longestWord = "";
        int maxLength = 0;

        for (String word : words) {
            // Remove punctuation if any (optional)
            word = word.replaceAll("[^a-zA-Z]", "");

            if (word.length() > maxLength) {
                maxLength = word.length();
                longestWord = word;
            }
        }

        System.out.println("Longest word: " + longestWord);
        // System.out.println("Length: " + maxLength);

        sc.close();
    }
}
