package Practice;

import java.util.Arrays;

public class IRS {

	public static void main(String[] args) {
		int arr[] = {20,50,60,90,80,30};
		int key=60;
		System.out.println("Before:"+Arrays.toString(arr));
		insertion(arr);
		System.out.println("After:"+Arrays.toString(arr));
		rotated(arr);
		System.out.println("Rotation of Arrays:"+Arrays.toString(arr));
		int result = serach(arr,key);
		if(result==-1) {
			System.out.println("Not Found");
		}else {
			System.out.println("Found");
		}
		
	}

	
	

	private static int serach(int[] arr, int key) {
		int first = 0, last = arr.length -1;
		while(first<=last) {
			int mid = (first+last)/2;
			if(key == arr[mid]) {
				return mid;
			}if(arr[first]<arr[mid]) {
				if(key>=arr[first] && key<arr[mid])
				{
					last = mid-1;
				}else {
					first = mid+1;
				}
			}
			else {
				if(key>arr[mid] && key<=arr[last]) {
					first = mid+1;
				}else {
					last= mid-1;
				}
			}
		}
		return -1;
	}



	private static void rotated(int[] arr) {
		int first =0 ,last = arr.length-1;
		int k = (first+last)/2;
		int n = arr.length;
		
		reverse(arr,0,k-1);
		reverse(arr,k,n-1);
		reverse(arr,0,n-1);
		
	}

	private static void reverse(int[] arr, int first, int last) {
		while(first<last) {
			int temp = arr[first];
			arr[first] = arr[last];
			arr[last] = temp;
			last--;
			first++;
		}
		
	}

	private static void insertion(int[] arr) {
		int temp,j;
		for(int k=1;k<arr.length;k++) {
			temp = arr[k];
			j = k-1;
			while(j>=0 && temp<arr[k]) {
				arr[j] = arr[j+1];
				j++;
			}
			arr[j+1] = temp;
		}
		
	}

}
