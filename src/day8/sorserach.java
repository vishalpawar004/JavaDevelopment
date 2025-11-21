package day8;

import java.util.Arrays;

public class sorserach {

	public static void main(String[] args) {
		int arr[] = {50,60,10,30,20,40};
		int key = 20;
	
      
		day8.insertionsort.insertion(arr);
		System.out.println("Isertion of Arrays"+Arrays.toString(arr));
		 
        int mid = arr.length/2;
       
        rotate(arr,mid);
       System.out.println("Rotated a Arrays"+Arrays.toString(arr));
		  int res =binary(arr,0,arr.length-1,key);
		
	 if(res ==-1) {
			 System.out.println("Not Found");
	 }else {
		 System.out.println("Found");
		 }
	}

	
	//Reverse Helper
	private static void rotate(int[] arr, int k) {
		int n = arr.length;
	
		reverse(arr, 0, k - 1); // full reverse  [60,50,40,30,20,10]
//		System.out.println("Full Reverse"+Arrays.toString(arr));
		
		
        reverse(arr, k, n - 1);  // start value reverse [40,50,60,30,20,10]
//        System.out.println("start Reverse"+Arrays.toString(arr));
        
        reverse(arr, 0, n - 1); // remaining value reverse [40,50,60,10,20,30]
//        System.out.println("remaining Reverse"+Arrays.toString(arr));
	}


// Reverse
	private static void reverse(int[] arr, int i, int j) {
		 while(i<j) {
		
			 int  temp =  arr[i];
			 arr[i]=arr[j];
			 arr[j] = temp;
			 
			 i++;
			 j--;
		 }
		 
	}



	public static int binary(int[] arr, int first, int last,int key) {
		
		
			while(first<=last) {
			int mid = (last+first)/2;
				if(key == arr[mid]) {
					
					return mid;
				}
				if (arr[first] <= arr[mid]) {
	                if (key >= arr[first] && key < arr[mid]) {
	                    last = mid - 1;
	                } else {
	                    first = mid + 1;
	                }
	            }
				
				else {
	                if (key > arr[mid] && key <= arr[last]) {
	                    first = mid + 1;
	                } else {
	                    last = mid - 1;
	                }
	            }
				
			}
			return -1;
	}

}
