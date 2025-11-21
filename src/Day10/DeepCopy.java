package Day10;

public class DeepCopy {

	public static void main(String[] args) {
		Student s1 = new Student(256,"Alice",89.6);
		Student s2 = new Student(478,"hit",78.2);
		System.out.println(s1);
		System.out.println(s2);
		s2.setSname("Tina");
		System.out.println(s1==s2);
		System.out.println(s2.getSname());
	}

}
