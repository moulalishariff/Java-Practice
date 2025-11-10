import java.util.*;

public class LeaderElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Leader elements in the array:");

        int maxFromRight = arr[n - 1];

        List<Integer> leaders = new ArrayList<>();
        leaders.add(maxFromRight);
        
        // Traverse array from right to left
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > maxFromRight) {
                maxFromRight = arr[i];
                leaders.add(maxFromRight);
                
            }
        }
        // Collections.reverse(leaders);
        System.out.println(leaders);
        sc.close();
    }
}
