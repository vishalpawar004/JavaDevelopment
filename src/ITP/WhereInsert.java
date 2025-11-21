package ITP;

import java.util.Arrays;
import java.util.Scanner;

public class WhereInsert {

	public static void main(String[] args) {
		int arr [] = {2,5,7,8};
		int key=5;
		Arrays.sort(arr);
		Scanner sc = new Scanner(System.in);
		int result = search(arr,key);
		
		      System.out.println("Insert in the arr :"+result);
	           
		
			
	}
	
	static int search(int arr[],int key) {
		int l= 0,h=arr.length-1;
		while(l<=h) {
			int mid = (l+h)/2;
			if(key == arr[mid]) {
				return mid;
			}else if(key<arr[mid]) {
				h = mid-1;
			}else {
				l = mid+1;
			}
		}
		return l; // return least number which give where to insert
	}
	


}
