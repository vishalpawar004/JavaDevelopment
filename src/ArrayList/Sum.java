package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Sum {
public static void main(String[] args) {
	ArrayList<Integer> list = new ArrayList<>();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Size:");
	int size = sc.nextInt();
	for(int i=0;i<size;i++) {
		int num = sc.nextInt();
		list.add(num);
	}
	int sum =0;
	System.out.println(list);
	for(int i=0;i<size;i++) {
		sum += list.get(i);
	}
	
	System.out.println("Sum Of Element:"+sum);
}
}
