package firstjava;
import java.util.Scanner;

public class Switch {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Number:");
			System.out.println("1.Add");
			System.out.println("2.Sub");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter the two Number:");
				int a = sc.nextInt();
				int b = sc.nextInt();
				System.out.println("Add:"+(a+b));
				break;
			case 2:
				System.out.println("Enter the two Number:");
				 a = sc.nextInt();
				 b = sc.nextInt();
				 System.out.println("Sub:"+(a-b));
				 break;
			default:
				System.out.println("Invalid Statment");
				break;
			}
			
		}
	
}
