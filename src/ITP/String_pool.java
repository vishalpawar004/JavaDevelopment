package ITP;

public class String_pool {
	public static void main(String[] args) {
		String name = "Alice"; //1000
		String name2 = "Alice"; //1000
		String name1 = new String("Ben"); //2000
		String name4 = "Ben"; //3000
		
		System.out.println(name.equals(name2));
		System.out.println(name1.equals(name4));
		System.out.println(name1 == name4);
	}

}
