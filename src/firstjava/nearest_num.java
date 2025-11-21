package firstjava;

import java.util.Scanner;

public class nearest_num {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the end point:");
		int n = sc.nextInt();
		System.out.println("Enter the Start point:");
		int m = sc.nextInt();
		
		int rem = n%m;
		int low = n - rem;
		int upp = low - m;
		int closest;
		if(n-low <= upp-n )
			closest = low;
		else
			closest = upp;
		
	
		System.out.println("Closest number to " + n + " that is divisible by " + m + " is: " + closest);

	}

}
