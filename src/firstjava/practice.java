package firstjava;


import java.util.Scanner;

public class practice {
	
	static void rev(int[] arr,int start,int end) {
		while(start<end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
	}
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Size:");
		int n = sc.nextInt();
		System.out.println("Enter the Element");
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter the rotation position:");
		int k = sc.nextInt();
		k = k%n;
		rev(arr,0,k-1); // k position
		rev(arr,k,n-1); // Remainder element reverse
		rev(arr,0,n-1); // whole array reverse
		
		for(int num : arr) {
			System.out.print(num+" ");
		}
	}

}
