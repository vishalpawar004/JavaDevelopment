package Day18;

public class MainStudent {
	public static void main(String[] args) {
		try {
			Student s1 = new Student("Alice");
			System.out.println(s1);
			Student s2 = new Student("");
		}catch(Exception e1)
		{
			System.out.println(e1.getMessage());
		}
		
	}
}
