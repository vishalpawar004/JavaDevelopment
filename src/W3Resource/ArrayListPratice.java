package W3Resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import firstjava.foreach;

public class ArrayListPratice {

	public static void main(String[] args) {
//		Write a Java program to create an array list, add some colors (strings) and print out the collection.
		
//		List<String> list = new ArrayList(Arrays.asList("Red","Blue","Green","Yellow"));
//		
//		for(String element:list) {
//			System.out.println(element);
//		}
//		Write a Java program to insert an element into the array list at the first position.
		List<String> list = new ArrayList(Arrays.asList("Red","Blue","Green","Yellow"));
		
//		list.add(0, "Orange");
//		System.out.println(list);
//		System.out.println(list.get(2));
		
//		Write a Java program to update an array element by the given element.
		
		list.set(1,"Black");
		System.out.println(list);
		
//		Write a Java program to remove the third element from an array list.
		
		list.remove(2);
		System.out.println(list);
		
//		Write a Java program to search for an element in an array list.
		System.out.println(list.contains("Yellow"));
		
//		Write a Java program to sort a given array list.
		Collections.sort(list);
		System.out.println(list);
		
		
		List<Integer> desc = new ArrayList(Arrays.asList(25,7,6,41,23,54));
		
		desc.sort((a,b)-> b-a);
		System.out.println(desc);
		
		
		List<Student> student = new ArrayList();
		student.add(new Student(25,"Alice",84.6));
		student.add(new Student(21,"John",70.6));
		student.add(new Student(18,"Gogo",71.5));
		
		
//		Write a Java program to sort an ArrayList of custom objects by a specific attribute using Comparator.comparing().
		
		student.sort(Comparator.comparing(Student::getAge));
		System.out.println("Sorted BY Age");
		student.forEach(System.out::println);
		
		List<Integer> num = new ArrayList(Arrays.asList(4,8,6,9,3));
		Collections.reverse(num);
		System.out.println(num);
		
	}
}
