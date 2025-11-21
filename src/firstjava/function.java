package firstjava;

public class function {
	
	static void add() {
		System.out.println(5+8);
	}
	
	static int sub(int a ,int b) {
		return b-a;
	}
	
 static	void name() {
		System.out.println("Vishal Pawar");
	}
	public static void main(String[] args) {
		add();
		int sub = sub(2,8);
		System.out.println(sub);
		name();
	}
	
}
