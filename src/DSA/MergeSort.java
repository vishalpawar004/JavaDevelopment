package DSA;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int arr[] = {7,8,2,4,5,6,9,1};
		
		split(arr,0,arr.length-1);
		System.out.println("After:"+Arrays.toString(arr));
	}

	private static void split(int[] arr, int first, int last) {
		if(first<last) {
			int mid = (last+first)/2;
			split(arr,first,mid);
			split(arr,mid+1,last);
			merge(arr,first,mid,last);
		}
		
	}

	private static void merge(int[] arr, int first, int mid, int last) {
		int i=first;
		int j = mid+1;
		int k=first;
		int brr[] = new int[last+1];
		
		
			while(i<=mid && j<=last) {
				if(arr[i]<=arr[j]) {
					brr[k] = arr[i];
					i++;
				}else {
					brr[k] = arr[j];
					j++;
				}
				k++;
			
			
		}
		if(i>mid) {
			while(j<=last) {
				brr[k] = arr[j];
				j++;
				k++;
			}
		}else {
			while(i<=mid) {
				brr[k] = arr[i];
				i++;
				k++;
				
			}
		}
		for(int z = first; z<=last;z++) {
			arr[z] = brr[z];
		}
	}

}
