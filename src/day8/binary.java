package day8;

public class binary {
	public static void main(String[] args) {
		int arr[] = {2,4,5,6,8};
		int key =4;
		int first =0;
		int last = arr.length;
		int mid;
		
		while(first>last) {
			mid = (first+last)/2;
			if(key==arr[mid]) {
				System.out.println("Found");
			}else if(key>arr[mid]) {
				first = mid+1;
			}else {
				last = mid-1;
			}
		}
		
		
	}
	

}
