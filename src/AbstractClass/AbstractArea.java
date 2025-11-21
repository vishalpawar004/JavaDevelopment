package AbstractClass;

public class AbstractArea {
	public static void main(String[] args) {
//		figure f = new figure(2,3); illegal now
		
		rectangle r = new rectangle(5,6);
		trangle s = new trangle(4,3);
		
		System.out.println(s.area());
		System.out.println(r.area());
		
	}
}
