import java.util.*;
class RotateArray
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size: ");
		int n=sc.nextInt();
        
        int[] arr=new int[n];
        System.out.print("Enter numbers: ");
        for(int i=0; i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter rotation size: ");
        int k=sc.nextInt();
        int[] rot=new int[n];

        k=k%n;

        for(int i=0; i<n; i++){
           rot[(i+k)%n]=arr[i];
        }
        for(int num: rot){
            System.out.print(num +" ");
        }
        
        // for(int i=0; i<n-2; i++){
        //     if(arr[i+1]-arr[i]!=0){
        //         System.out.println(arr[i]+1);
        //     }
        // }
        // System.out.println(arr[n-2]+1);
        sc.close();
	}
}