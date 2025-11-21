package firstjava;

import java.util.Arrays;
import java.util.Scanner;

public class reverse {
	public static void main(String[] args) {
		
		int arr[]= {25,23,89,15,12};
		Scanner sc= new Scanner(System.in);
		System.out.println("Orginal Arrays:");
		System.out.println(Arrays.toString(arr));
		System.out.println("Reverse Arrays:");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
			
		}
		System.out.print(Arrays.toString(arr));
		
	
		
		
	}

}
