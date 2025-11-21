package Day34;

public class RectangleDrive {

	public static void main(String[] args) {

		Rectangle r = (l, b) -> {
			System.out.println("Area of Rectangle");
			
			return l*b;
			
		};

	 int area =	r.area(4, 4);
	 System.out.println(area);
	}
}
