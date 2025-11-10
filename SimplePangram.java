import java.util.*;

public class SimplePangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().toLowerCase();

        // Use a Set to store unique letters
        Set<Character> letters = new HashSet<>();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                letters.add(ch);
            }
        }

        if (letters.size() == 26)
            System.out.println("The sentence is a Pangram.");
        else
            System.out.println("The sentence is NOT a Pangram.");

        sc.close();
    }
}
