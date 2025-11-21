package ArrayList;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicateArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of ArrayList");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the Element");
		for(int i=0;i<size;i++) {
			
			 arr[i] = sc.nextInt();
		}
		
		System.out.println("Before:"+Arrays.toString(arr));
		
		for(int i=0;i<size;i++) {
			for(int j=i+1;j<size;j++) {
				if(arr[i]==arr[j]) {
					arr[j] = arr[size-1];
					size--;
					j--;
				
				}
			}
		}
		
		int[] array1 = Arrays.copyOf(arr, size);
        
        // Printing the array with unique values.
        System.out.println();
        System.out.println("Array with unique values : ");
         
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i] + "\t");
        }

	}

}
