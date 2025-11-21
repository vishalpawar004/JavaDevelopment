package Practiceforcollection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDemo3 {
	public static void main(String[] args) {
		
		Address address1 = new Address(1,"Flat","Pune");
		Address address2 = new Address(2,"Bungala","Bengaluru");
		Address address3 = new Address(3,"Plot","Mumbai");
		Student s1 = new Student(25,"Virat",89.5,address1);
		Student s2 = new Student(32,"John",98.9,address2);
		Student s3 = new Student(23,"Bob",65.7,address3);
		List<Student> students = new ArrayList(Arrays.asList(s1,s2,s3));
		
//		System.out.println(students);
		String search = "Mumbai";
		
		for(Student student:students ) {
			if(student.getAddress().getCity().equals(search)) {
				System.out.println(student);
			}
		}
	}

}
