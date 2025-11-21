package ITP;


import java.util.Arrays;
import java.util.Scanner;

public class user_mobile {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		long mob[]= new long[3];
		int even,odd;
		for(int i=0;i<3;i++) {
			System.out.println("Enter the  "+(i+1)+" User Number:");
			mob[i] = sc.nextLong();
		}
	
			System.out.println(Arrays.toString(mob));
			
			for(int i=0;i<3;i++) {
				even=0;
				odd = 0;
				
				long num = mob[i];
				while(num>0) {
					long digit = num%10;
					if(digit%2==0) {
						even++;
					}else {
						odd++;
					}
					num = num/10;
				}
				System.out.println("User "+(i+1)+" Even:"+even);
				System.out.println("User "+(i+1)+" Odd:"+odd);
				
				if(even>odd) 
					System.out.println("Even is Bayus");
				else if(even<odd)
					System.out.println("Odd is Bayus");
				else
					System.out.println("Netural");
				
			}
			
		
	}

}
