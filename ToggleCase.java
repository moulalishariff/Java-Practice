import java.util.*;

class ToggleCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s=sc.nextLine();
        
        StringBuilder toggled = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isUpperCase(ch))
                toggled.append(Character.toLowerCase(ch));
            else if (Character.isLowerCase(ch))
                toggled.append(Character.toUpperCase(ch));
            else
                toggled.append(ch); // keep numbers/spaces/symbols unchanged
        }
        System.out.println("Toggled case: " + toggled);
        sc.close();
    }
}