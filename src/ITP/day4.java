package ITP;



public class day4 {
	static	class first{
	public	String name = "vishal pawar";
	int age = 23;
	static void fun(String name) {
		System.out.println(name);
	}
		void person() {
			System.out.println("Hi My name is "+name+" and My age is "+age);
		}
		
	}
	public static void main(String[] args) {
		first myobj = new first();
		myobj.fun("Hello");
		System.out.println(myobj.name);
		myobj.person();
	}
}
