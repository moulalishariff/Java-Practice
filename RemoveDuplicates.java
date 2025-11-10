import java.util.*;
class RemoveDuplicates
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
        
        Set<Integer> ss=new HashSet<>();
        for(int num: arr){
            ss.add(num);
        }
        for(int num: ss){
            System.out.print(num+" ");
        }
        sc.close();
	}
}