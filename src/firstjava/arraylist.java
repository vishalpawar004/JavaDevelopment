package firstjava;
import java.util.ArrayList;
import java.util.Scanner;
public class arraylist {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size:");
		int size = sc.nextInt();
		System.out.println("Enter the Element:");
		for(int i=0;i<size;i++) {
			int num  = sc.nextInt();
			list.add(num);	
		}
		for(int i=0;i<size;i++) {
			for(int j=i+1;j<size;j++) {
				
				if(list.get(i)==list.get(j)) {
					System.out.println("Fount The Element Index:"+i+" Element:"+list.get(i));
				}
			}
		}
	
	}
}
