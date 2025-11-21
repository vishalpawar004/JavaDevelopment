package Dynamic_Method_Dispatch;

public class mainMethod {
	public static void main(String[] args) {
		A a = new B(); //A refers to an  B Objects
		B b = new C(); //B refer to an C Objects	
		A c = new A(); //A refer to an A Object
		// because A -> B,C refer but B,C can't not refer to A it is parents same as C also not refer a B
		a.show();
		b.show();
		c.show();
		
	}
}
