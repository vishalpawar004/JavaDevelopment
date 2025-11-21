package InterfacePractice;

public class ClassAB implements ExtendedB,ExtendedA {
	public void meth1() {
		System.out.println("Implements meth1() for A");
	}

	@Override
	public void meth2() {
		// TODO Auto-generated method stub
		System.out.println("Implements meth2() for A");
		
	}

	@Override
	public void meth3() {
		// TODO Auto-generated method stub
		System.out.println("Implements meth3() for B");
		
	}
}
