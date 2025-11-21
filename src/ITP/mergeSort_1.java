package ITP;

import java.util.Arrays;

public class mergeSort_1 {
	public static void main(String[] args) {
		int arr[] = {2,8,15,18,19,20};
		int brr[] = {5,9,12,17};
		int crr[] = new int[arr.length+brr.length];
		System.out.println("Arr before the Merge :"+Arrays.toString(arr));
		System.out.println("brr before the Merge:"+Arrays.toString(brr));
		MergeTwoWaySort(arr,brr,crr);
		
		
	}

	private static void MergeTwoWaySort(int[] arr, int[] brr, int[] crr) {
		int i=0,j=0,k=0;
		int m=arr.length,n=brr.length;
		
		// Compare the both Arrays [arr and brr ];
		while(i<m &&j<n) {
			if(arr[i]<brr[j]) {
			crr[k++] = arr[i++];
		}else {
			crr[k++] = brr[j++];
		}
		}
		// Remaining element to be executed
			while(i<m) {
				crr[k++]=arr[i++];
			}
			while(j<n) {
				crr[k++] =brr[j++];
			}
			
			// Now Executed The Arrays
			System.out.println(Arrays.toString(crr));
		
		
	}
		
}
