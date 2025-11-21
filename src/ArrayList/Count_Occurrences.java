package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Count_Occurrences {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int duplicateCount=0;	
		System.out.println("Enter the Size:");
		int size = sc.nextInt();
		boolean visiter[] = new boolean[size];
		for(int i=0;i<size;i++) {
			int num = sc.nextInt();
			list.add(num);
		}
		for(int i=0;i<size;i++) {
			if (visiter[i]) continue; //  skip already counted elements
			int count=1;
			for(int j=i+1;j<size;j++) {
				if(list.get(i).equals(list.get(j))) { // check the element is equal 
					visiter[j] = true;
					count++;
				}
			}
			if(count>1) {
				System.out.println(list.get(i)+" occur "+count+" times"); // count the how many times
				duplicateCount++;
			}
		
		}
		System.out.println("Total Count_Occurrences:"+duplicateCount);

	}

}
