package firstjava;

import java.util.Arrays;
import java.util.Scanner;

public class largest_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("Enter the Size of Array");
		n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the Number");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();		
		}
		
		System.out.println(Arrays.toString(arr));
		int max = arr[0];
		int min = arr[0];
		for(int i=0;i<n;i++) {
			if(max<arr[i])
				max= arr[i];
			else if(min>arr[i])
				min = arr[i];
		}
		System.out.println("Max:"+max);
		System.out.println("Min:"+min);
	}

}
