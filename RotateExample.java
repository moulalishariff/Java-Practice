import java.util.*;

public class RotateExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input array size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        // Step 2: Input array elements
        Integer[] arr = new Integer[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Input number of positions to rotate
        System.out.print("Enter number of positions to rotate (k): ");
        int k = sc.nextInt();

        // Step 4: Convert array to list for rotation
        List<Integer> numbers = new ArrayList<>(Arrays.asList(arr));

        // Step 5: Rotate the list
        System.out.println("Before rotation: " + numbers);
        Collections.rotate(numbers, k);
        System.out.println("After rotation:  " + numbers);

        sc.close();
    }
}
