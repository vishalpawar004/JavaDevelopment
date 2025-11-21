package Day10;

public class SwallowCopy {
	public static void main(String[] args) {
		Student s1 = new Student(123,"John",89.2);
		System.out.println(s1);
		System.out.println(s1.getSname());		
		Student s2 = s1;
		System.out.println(s2.getSname());
		s2.setSname("ROhn");
		System.out.println(s1.getSname());
		System.out.println(s1);
		s1.setPer(45.6);
		System.out.println(s2.getPer());
}

}

