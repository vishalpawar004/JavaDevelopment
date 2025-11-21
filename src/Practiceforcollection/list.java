package Practiceforcollection;

import java.util.ArrayList;
import java.util.List;

public class list {

	public static void main(String[] args) {
		List<Student> students = new ArrayList();
		Student s1 = new Student(25,"Virat",89.5);
		Student s2 = new Student(32,"John",98.9);
		Student s3 = new Student(23,"Bob",65.7);
		
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
//		List<Student> students2 = new ArrayList(Arrays.asList(s1,s2,s3));
//		System.out.println(students2);
		
//		display all name
		
//		for(Student student:students) {
//			System.out.println(student.getName());
//		}
		
		// the display max per form student
		double maxper =0;
		Student Topperstudent = null;
		
	for(Student student:students) {
			if(student.getPer()>maxper) {
				maxper = student.getPer();
				Topperstudent = student;
			}
			
		
		}
		System.out.println(Topperstudent);
		
	}
}
