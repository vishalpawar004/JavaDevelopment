package day8;

import java.util.Arrays;

public class insertionsort {

	public static void main(String[] args) {
		int arr[] = {5,8,9,2,3};
		System.out.println("Before:"+Arrays.toString(arr));
		insertion(arr);
	}

	static void insertion(int[] arr) {
		int temp,j;
		for(int k=1;k<arr.length;k++) {
			temp = arr[k];
			j = k-1;
			while(j>=0 && temp<arr[j]) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1]= temp;
		}
		System.out.println("After:"+Arrays.toString(arr));
		
	}
	
	

}
