package ITP;

import java.util.Arrays;

public class binarySerach {
	public static void main(String[] args) {
		int arr[] = {3,6,7,8,10,11,13,14};
		int key = 7;
		int n =arr.length;
//		Arrays.sort(arr);
		System.out.println("After the Sorting Array:"+Arrays.toString(arr));
	int result = binary(arr,key,n);
	if(result == 0) {
		System.out.println("Element not found");
	}else {
		System.out.println("Element is found:"+(result+1));
	}
	}
	
	static int binary(int[] arr, int key,int n) {
		int l = 0 , h = n -1;
		while(l<=h) {
		int	mid = (l+h)/2;
		
			if(key==arr[mid]) {
				return mid;
			}
			else if(key<arr[mid]) {
				h = mid - 1;
			
			}else {
				l = mid+1;
				
			}
		}
		return 0;
	}
}

