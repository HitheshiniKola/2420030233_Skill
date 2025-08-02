package Myproject;
import java.util.*;

public class Date_example {
	public static void main(String args[]) {
		Date d=new Date();
		System.out.println("Current date is "+d);
		int month=d.getMonth();
		System.out.println("Current month is "+month);
		int year=d.getYear();
		System.out.println("Year is "+year);
		System.out.println("Minutes "+d.getMinutes());
		System.out.println("Hours"+d.getHours());
		
	}
	

}
