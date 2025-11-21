package firstjava;

public class remove_specific {
	public static void main(String[] args) {
//		Write a Java program to remove a specific element from an array.
		
		int arr[] = {  1789, 2035, 1899, 1456, 2013, 
			    1458, 2458, 1254, 1472, 2365, 
			    1456, 2265, 1457, 2456};
		
		 int num = 2035;
		 for(int i=0;i<arr.length;i++) {
			
				 if(arr[i]==num) {
					 for(int k=i;k<arr.length-1;k++) {
						 arr[k] = arr[k+1];
					 }
				
			}
			 
		 }
		 
		 for(int i=0;i<arr.length;i++) {
			 System.out.println(arr[i]+" ");
		 }
	}
}
