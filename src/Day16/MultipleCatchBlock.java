package Day16;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleCatchBlock {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
	
		
		try {
			System.out.println("Enter the Numerator:");
			int numerator = sc.nextInt();
			System.out.println("Enter the Denominator:");
			int denominator = sc.nextInt();
			double result = numerator/denominator ;
			System.out.println("Result:"+result);
			
		}catch(InputMismatchException e1) {
			System.out.println("Please enter the interger number:");
		
		}
		

	}

}
