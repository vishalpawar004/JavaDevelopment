package firstjava;

import java.util.Scanner;

public class average {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int arr[]= new int[5];
		int sum =0;
		System.out.println("Enter the Number:");
		for(int i=0;i<5;i++) {
			arr[i]= sc.nextInt();
		}
		
		for(int i = 0;i<5;i++) {
			sum += arr[i];
		}
		double avg= sum/5;
		System.out.println("Avg:"+avg);
	}

}
