import java.util.*;

public class SumOfPrimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();
        System.out.print("Enter end: ");
        int end = sc.nextInt();

        int sum = 0;

        for (int i=start; i<=end; i++) {
            int count=0;
            if (i>1) {
                for(int j=1; j<=i; j++) {
                    if (i%j==0) {
                        count++;
                    }
                }
                if (count == 2) {  // only divisible by 1 and itself
                    sum += i;
                }
            }
        }

        System.out.println("Sum of primes between " + start + " and " + end + " is: " + sum);
        sc.close();
    }
}
