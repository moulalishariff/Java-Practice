import java.util.*;
class DigitSum
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		
		while(n>9){
			int s=0;
			while(n>0){
				int d=n%10;
				s+=d;
				n/=10;
			}
			n=s;
		}
		System.out.println("Sum is: "+ n);
        sc.close();
	}
}