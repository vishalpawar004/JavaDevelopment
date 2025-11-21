package DSA;

import java.util.Arrays;

public class rotated_left {

	public static void main(String[] args) {
		int arr[] = {4,5,8,7,2,1};
		int key = 3;
		rotated(arr,key);
		System.out.println(Arrays.toString(arr));

	}

	private static void rotated(int[] arr, int key) {
		int n = arr.length;
		reverse(arr,0,key-1);
		reverse(arr,key,n-1);
		reverse(arr,0,n-1);
		
	}

	private static void reverse(int[] arr, int first, int last) {
			while(first<last) {
				int temp = arr[first];
				arr[first] = arr[last];
				arr[last] = temp;
				first++;
				last--;
			}
		
	}

}
