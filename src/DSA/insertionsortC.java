package DSA;

import java.util.Arrays;

public class insertionsortC {
	public static void main(String[] args) {
		int arr[] = {8,5,6,9,2};
		
	
		System.out.println("Before:"+Arrays.toString(arr));
		
		
		InsertionSort(arr);
		
		
	}

public	static void InsertionSort(int[] arr) {
		int temp,j;
		for(int k=1;k<arr.length;k++) {
			temp = arr[k];
			j = k-1;
			while(j>=0 && temp<arr[j]) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = temp;
		}
		
		
		System.out.println("After: "+Arrays.toString(arr));
	}
}
