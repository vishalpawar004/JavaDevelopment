/**
 * 
 */
package firstjava;
import java.util.Scanner;
public class firstproject {
	public static void main(String [] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num = sc.nextInt();
		
		
			
				for(int i=2;i<=num;i++) {
					boolean isprime = true;
					for(int j=2;j<=i/2;j++) {
						if(i%j==0) {
							isprime = false;
							break;
						}
					}
					if(isprime) {
						System.out.println(i);
					}
				}
			
			
		
	}

}
