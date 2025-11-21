package firstjava;

import java.util.Scanner;

public class Sum_array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum =0;
		int arr[]= new int[5];
		System.out.println("Enter the Number:");
		for(int i=0;i<5;i++) {
			arr[i] = sc.nextInt();
			
		}
		
		for(int i=0;i<5;i++) {
			sum += arr[i];
		}
		System.out.println("Sum:"+sum);
	}

}
