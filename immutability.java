package my_project;
import java.util.*;
public class immutability {
	public static void main(String args[]) {
	String s = "Hello";
    s.concat(" World");
    System.out.println(s); 

    s = s.concat(" World");
    System.out.println(s); 
}
}
