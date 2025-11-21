package Day27;

import java.util.ArrayList;
import java.util.List;

public class ArrayListdemo   {

	public static void main(String[] args) {
		List<Student> fystudents = new ArrayList();
		Address address1 = new Address(1,"flat","Bengaluru");
		Address address2 = new Address(2,"Bunglow","Delhi");
		Address address3 = new Address(3,"Penthouse","Mumbai");
		Student s1 = new Student(18,"virat",98.5);
		Student s2 = new Student(19,"rohit",89.7);
		Student s3 = new Student(15,"Uv",56.4);
		
		
		
		fystudents.add(s1);
		fystudents.add(s2);
		fystudents.add(s3);
		
		
		
	}
}
