package Hackerrank;

import java.util.Scanner;

public class thirdtask {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Total number to print");
		int t= sc.nextInt();
		for(int i=0;i<=t;i++) {
			try {
				System.out.println("Enter the number");
				 long x=sc.nextLong();
	                System.out.println(x+" can be fitted in:");
	                if(x>=-128 && x<=127)System.out.println("* byte");
	                if(x>=-32768  && x<=32768  )
	                System.out.println("* short");
	                if(x>=Integer.MIN_VALUE && x<=Integer.MAX_VALUE )
	                System.out.println("* int");
	                if(x>=Long.MIN_VALUE && x<=Long.MAX_VALUE )
	                System.out.println("* long");
				
			}catch(Exception e) {
				System.out.println(sc.next()+" can't be fitted anywhere.");
			}
		}
		
	
	}
	
}
