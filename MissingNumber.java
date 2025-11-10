import java.util.*;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (total numbers including missing): ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];
        System.out.println("Enter " + (n - 1) + " numbers:");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        
        // for (int i = 0; i < n - 1; i++) {
        //     if (arr[i] != i + 1) {
        //         System.out.println(i + 1);
        //         sc.close();
        //         return;
        //     }
        // }
        
        
        // Arrays.sort(arr);

        for (int i = 0; i < n - 1; i++) {
            if (arr[i + 1] - arr[i] != 1) {
                System.out.println("Missing number: " + (arr[i] + 1));
                sc.close();
                return;
            }
        }

        System.out.println("Missing number " + (arr[n - 1] + 1));
        
    }
}
