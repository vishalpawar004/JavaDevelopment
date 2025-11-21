package DSA;

public class binarySearch {
	public static void main(String[] args) {
		int arr [] = {2,4,5,6,7,8,9};
		int key = 8;
	int res = 	binary(arr,0,arr.length-1,key);
	if(res == -1)
	{
		System.out.println("Not Found");
	}
	else 
	{
		System.out.println("Found:"+res);
	}	
	
	}

	
	private static int binary(int[] arr, int first, int last, int key) {
		while(first<=last) {
			int mid = (last+first)/2;
			if(arr[mid] == key)
			{
				return mid+1;
				
			}
			else if(arr[mid]>key)
			{
				last  = mid-1;
			}
			else 
			{
				first = mid+1;
			}
			
		}
		
		return -1;
	}
}
