package Collection;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(45);
		list.add(123);
		list.add(21);
		System.out.println(list);
		
		list.set(2, 999);
		System.out.println(list);
		
	
	}

}
