import java.util.*;

public class PasswordStrengthRegex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        // ✅ Regular expression pattern for strong password
        String regex = 
        "^(?=.*[a-z])
        (?=.*[A-Z])
        (?=.*\\d)
        (?=.*[!@#$%^&*()])
        .{8,}$";

        if (password.matches(regex)) {
            System.out.println("✅ Strong Password!");
        } else {
            System.out.println("❌ Weak Password. It must contain:");
            System.out.println("- At least 8 characters");
            System.out.println("- At least one uppercase letter");
            System.out.println("- At least one lowercase letter");
            System.out.println("- At least one digit");
            System.out.println("- At least one special character (!@#$%^&*())");
        }

        sc.close();
    }
}
