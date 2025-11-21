package Practice;

import java.util.Arrays;

public class bubblesort {
	public static void main(String[] args) {
		int arr[] = {5,7,8,6,9};
		System.out.println("Before"+Arrays.toString(arr));
		bubble(arr);
	}

	private static void bubble(int[] arr) {
		int temp;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			
		}
		
		System.out.println("After"+Arrays.toString(arr));
		
	}
}
