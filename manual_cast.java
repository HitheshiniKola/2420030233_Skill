package my_project;
import java.util.*;
public class manual_cast {
	public static void main(String args[]) {
		  
		  System.out.println("Enter value: ");
		  Scanner sc=new Scanner(System.in);
		  float a=sc.nextFloat();
		  int b=(int)a;
		  System.out.println("Casted value is:"+b);
	}
}
