package firstjava;

import java.util.Arrays;

public class linear_search {

	public static void main(String[] args) {
		int arr[] = {20,50,30,80,70};
		int key = 50;
		int result=linear( arr,key);
		System.out.println(Arrays.toString(arr));
		if(result == -1) {
			System.out.println("Not Found");
		}
		else {
			System.out.println("Found Element:"+result);
		}
		
	}
	
	public static int linear(int arr[],int key) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				return i;
			}
		}
		return -1;
	}

}
