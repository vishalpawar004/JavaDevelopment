package DSA;

import java.util.Arrays;

public class lenearSearch {
	public static void main(String[] args) {
		int arr[] = {5,8,2,4,6};
		int key = 2;
		System.out.println("Before:"+Arrays.toString(arr));
		System.out.println("Search Value:"+key);
		int res =  lenear(arr,key);
		
		if(res == -1) {
			System.out.println("Not Found");
		}else {
			System.out.println(("Found:"+res));
		}
	}

	private static int lenear(int[] arr, int key) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				return i+1;
			}
		}
		return -1;
	}
}
