package Practiceforcollection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraylistDemo2 {

	public static void main(String[] args) {
		List<Student> fystudents = new ArrayList();
		Student s1 = new Student(25,"Virat",89.5);
		Student s2 = new Student(32,"Rahul",75.9);
		Student s3 = new Student(23,"Bob",65.7);
		
		fystudents.add(s1);
		fystudents.add(s2);
		fystudents.add(s3);
		
		List<Student> systudents = new ArrayList(Arrays.asList(new Student(77,"Shubman",98.5),new Student(33,"Hardik",59.5),new Student(63,"Surya",78.5)));
		
		List<Student> tystudents = new ArrayList();
		tystudents.add(new Student(4,"Abhi",78.5));
		tystudents.add(new Student(16,"Rishab",65.5));
		tystudents.add(new Student(17,"ABD",87.4));
		
		List<List<Student>> bca =new  ArrayList(Arrays.asList(fystudents,systudents,tystudents));
		
		
		
		for(int i=0;i<bca.size();i++) {
			Student topper = null;
			double maxper = 0;
			for(Student student:bca.get(i)) {
				if(student.getPer()>maxper) {
					maxper = student.getPer();
					topper = student;
				}
			}
			System.out.print("Topper of "+(i+1)+" year");
			System.out.println(String.format("Topper Student name is %s ID is %d per is %f",topper.getName(),topper.getRoll(),topper.getPer()));
		}
	}
}
