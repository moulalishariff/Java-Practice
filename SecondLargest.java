import java.util.*;
class SecondLargest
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
        
        int x=Integer.MIN_VALUE;
        int y=Integer.MIN_VALUE;

        // for(int num: arr){
        //     if(num> x){
        //         y=x;
        //         x=num;
        //     } else if(num>y && num!=x){
        //         y=num;
        //     }
        // }

        for(int i=0; i<n;i++){
            if (arr[i] > x) {
                y = x;
                x = arr[i];
            } else if (arr[i] > y && arr[i] != x) {
                y = arr[i];
            }
        }
        System.out.print("Second largest: "+y);
        sc.close();
	}
}