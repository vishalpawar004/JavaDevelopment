package firstjava;

import java.util.Scanner;

public class Remove_Duplicate {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
//		Remove Duplicates:
//			Take n integers in an array and remove duplicates. Print the array without duplicates.
		
		System.out.println("Enter the Size");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the Number:");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
			}
		
			for(int i=0;i<n;i++) {
				for(int j=i+1;j<n;j++) {
					if(arr[i]==arr[j]) {
						for(int k =j;k<n-1;k++) {
							arr[k] = arr[k+1] ;
						}
						n--;
						j--;
						
					}
				}
				
			}
			
			System.out.println("removing Duplicate array:");
			
			for(int i=0;i<n;i++) {
				System.out.println(+arr[i]);
			}
	}
}
