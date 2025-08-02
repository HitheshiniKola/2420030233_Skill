package my_project;
import java.util.*;
public class controlstatements {
	public static void main(String args[]) {
		int a;
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		if(a%2==0) {
			System.out.println("a is divisible by 2");
		}
		else if(a%2!=0) {
			System.out.println("a is not divisible by 2");
		}
		int b;
		b=sc.nextInt();
		if(a==b) {
			System.out.println("a is equal to b");
			
		}
		else if(a>b) {
			System.out.println("a is greater than b");
		}
		else {
			System.out.println("a is lesser than b");
		}
		
		
		
	}
}
