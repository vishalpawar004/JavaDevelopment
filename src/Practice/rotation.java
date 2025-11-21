package Practice;

import java.util.Arrays;

public class rotation {

	public static void main(String[] args) {
		int arr[] = {4,5,8,7,2,1};
		int d=3;
		System.out.println("Before:"+Arrays.toString(arr));
		rotate(arr,d);
		 
		System.out.println("After:"+Arrays.toString(arr));

	}

	private static void rotate(int[] arr, int d) {
		int n = arr.length;
		reverse(arr,0,d-1);
		reverse(arr,d,n-1);
		reverse(arr,0,n-1);
		
	}

	private static void reverse(int[] arr, int start, int end) {
		while(start<end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		
	}
	
	

}
