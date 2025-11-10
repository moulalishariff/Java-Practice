import java.util.*;
class GcdLcm
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter first number: ");
		int n1=sc.nextInt();
		
		System.out.println("Enter second number: ");
		int n2=sc.nextInt();

		int a=n1;
		int b=n2;

		while(a!=b){
			if(a>b){
				a=a-b;
			}
			else{
				b=b-a;
			}
		}
		int gcd=a;
		int lcm=(n1*n2)/gcd;

		System.out.println(gcd);
		System.out.println(lcm);
		
        sc.close();
	}
}