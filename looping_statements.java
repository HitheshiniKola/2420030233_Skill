package my_project;
import java.util.*;
public class looping_statements {
	public static void main(String args[]) {
		int n,f=1;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		if(n<0) {
			System.out.println("number cannot be negative");
		}
		else if(n==0 || n==1) {
			System.out.println(1);
		}
		else {
			for(int i=n;i>=1;i--) {
				f*=i;
			}
		}
		System.out.println(f);
	}
}
