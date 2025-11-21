package InterfacePractice;

public class mainbody {
	public static void main(String[] args) {
//		Clients cl = new Clients();   -- An interface is abstract by nature — it only has method declarations (or default methods).
		Callback cl = new Callback();
		cl.callback("vishal");
	}
}
