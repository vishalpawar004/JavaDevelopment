package ITP;

public class Bduplicate {
	public static void main(String[] args) {
		int arr[]= {2,4,4,4,5,8};
		int key = 4;
		int first = firstoccure(arr,key);
		int last = lastoccure(arr,key);
		
		System.out.println("First Index:"+first);
		System.out.println("Last Index:"+last);
	}

	 private static int firstoccure(int[] arr, int key) {
		int l = 0,h=arr.length -1,result =-1;
		while(l<=h) {
			int mid = (l+h)/2;
			if(key == arr[mid]) {
				result = mid;
				h = mid-1;
			}else if(key<arr[mid]) {
				h = mid-1;
			}else {
				l = mid+1;
			}
		}
		return result;
	}

	static int lastoccure(int[] arr, int key) {
		int l = 0,h=arr.length,result =-1;
		
		while(l<=h) {
			int mid = (l+h)/2;
			if(key == arr[mid]) {
				result = mid;
				 l = mid +1;
			}else if(key<arr[mid]) {
				h = mid -1;
			}else {
				l =mid +1;
			}
		}
		
		return result;
	}
	
}
