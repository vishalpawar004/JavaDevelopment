package firstjava;
import java.util.Scanner;
public class Armstrong_num {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.print("enter the Number:");
		int n = sc.nextInt();
//		int org=n;
//		int res=0,rem;
//		while(n!=0) {
//			rem = n%10;
//			res += rem*rem*rem;
//			n = n/10;
//		}
//		if(org==res) {
//			System.out.println("It is Armstrong number");
//		}else {
//			System.out.println("It is Not Armstrong number");
//		}
		
		for(int i=1;i<=n;i++) {
			int rem,res=0,org = i ;
			int temp = i;
				while(temp!=0) {
					rem = temp%10;
					res += rem*rem*rem;
					temp = temp/10;
				}
			
			if(org == res) {
				System.out.println(org);
			}
		}
	}

}
