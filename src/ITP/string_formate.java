package ITP;

public class string_formate {
	public static void main(String[] args) {
		System.out.println("Style-A");
		System.out.println(String.format("%-10s %-10d", "Tie",500));
		System.out.println(String.format("%-10s %-10d ","Belt",700));
		System.out.println(String.format("%-10s %-10d", "Trouser" ,1500));
		System.out.println(String.format("%-10s %-10d","Laptop",30000));
		System.out.println(String.format("%-10s %-10d","Total",300000));
		System.out.println();
		System.out.println("Style-B");
		
		System.out.println(String.format("%10s %10d", "Tie",500));
		System.out.println(String.format("%10s %10d ","Belt",700));
		System.out.println(String.format("%10s %10d", "Trouser" ,1500));
		System.out.println(String.format("%10s %10d","Laptop",30000));
		System.out.println(String.format("%10s %10d","Total",300000));
		System.out.println();
		System.out.println("Style-C");
	}
}
