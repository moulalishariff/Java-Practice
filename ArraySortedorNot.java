import java.util.*;

public class ArraySortedorNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter numbers:");
        for (int i = 0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        
        boolean asc=true;
        boolean desc=true;

        for(int i=0; i<n-1; i++){
            if(arr[i]>arr[i+1]){
                asc= false;
            }         
            if(arr[i]<arr[i+1]){
                desc= false;
            }
        }
        if(asc){
            System.out.println("The array is sorted in ascending order.");
        }
        else if(desc){
            System.out.println("The array is sorted in descending order.");
        }
        else{
            System.out.println("The array is not sorted.");
        }
        sc.close();
    }
}
