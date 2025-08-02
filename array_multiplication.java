package my_project;

import java.util.Scanner;

public class array_multiplication {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		int [][]a=new int[n][m];
		int [][]b=new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				a[i][j]=sc.nextInt();
				
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				b[i][j]=sc.nextInt();
			
			}
		}
		int [][]c=new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				for(int k=0;k<n;k++) {
				c[i][j]+=a[i][k]*b[k][j];
				System.out.print(c[i][j]+" ");
				
				}
			}
			System.out.println();
		}
		//System.out.println()
		
		
	}
}

}
