package ITP;

import java.util.Arrays;

public class InsertionSort {
	public static void main(String[] args) {
		int arr[] = {8,5,6,9,1};
		int temp,j;
		System.out.println("Before:"+Arrays.toString(arr));
		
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
