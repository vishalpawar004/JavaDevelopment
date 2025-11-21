package Day30;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {
	public static void main(String[] args) {
		Set<String>  name =new  TreeSet(Arrays.asList("Vishal","Aman","Rahul","Ganesh","Ratan"));
		Set<Integer> num = new TreeSet(Arrays.asList(10,20,50,60,80,30));
		System.out.println(num);
		System.out.println(name);
		
	}
}
