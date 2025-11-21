package Practice;

import java.util.Arrays;

public class secondlargest {
	public static void main(String[] args) {
	     int arr[] = {12,35,1,35,34,1};
//	    int res = getSecondLargest(arr);
	     
	     
	     
	    getSecondLargest(arr);
//	    System.out.println(res);
	
	    
	}
	 public static int getSecondLargest(int[] arr) {
	      
		 int size = arr.length;
	       for(int i=0;i<size;i++){
	           for(int j=i+1;j<size;j++) {
	        	   if(arr[i]<arr[j]) {
	        		   int temp = arr[i];
	        		   arr[i] =arr[j];
	        		   arr[j] = temp;
	        	   }
	              
	           } 
	       }
	       System.out.println(Arrays.toString(arr));
	           
		       int largest = arr[0];
		       int secondLargest = -1;
		       
	           for(int k=1;k<size;k++) {
	        	   if(arr[k]!=largest) {
	        		   secondLargest = arr[k] ;
	        		   break;
	        	   }
    
	       }
	       System.out.println("Seond Largest Number:"+secondLargest);
//	       return m
	       
	    
		return size;
	       
	       
	}
}
