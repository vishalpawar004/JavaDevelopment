package Practice;

import java.util.ArrayList;

public class subarr {

	public static void main(String[] args) {
		
		int arr[] = {5,4,1,3,5};
		
		int target = 12;
		
		ArrayList<Integer> ans = subarrSum(arr,target);
		
		System.out.println(ans);
	}

	private static ArrayList<Integer> subarrSum(int[] arr, int target) {
		ArrayList<Integer> result =new  ArrayList<>();
		int n = arr.length;
		int left =0,sum=0;
		for(int right =0;right<n;right++) {
			sum += arr[right];
			
			while(sum>target && left<=right) {
				sum -= left;
				left++;
			}
			if(sum == target) {
				
				result.add(left+1);
				result.add(right+1);
				return result;
			}
			
		}
		
		result.add(-1);
		return result;
		
		
		
	}
}
