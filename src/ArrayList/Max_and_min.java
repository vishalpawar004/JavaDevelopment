package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Max_and_min {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size:");
		int size = sc.nextInt();
		for(int i=0;i<size;i++) {
			int num = sc.nextInt();
			list.add(num);
		}
		int max = list.get(0);
		int min = list.get(0);
		for(int i=0;i<size;i++) {
			if(max<list.get(i)) {
				max = list.get(i);
			}else if(min>list.get(i))
			{
				min = list.get(i);
			}
		}
		System.out.println("max:"+max);
		System.out.println("Min:"+min);
	}
}
