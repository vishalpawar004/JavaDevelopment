package firstjava;
import java.util.Scanner;

public class Palidrome {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num = sc.nextInt();
		int org = num,res=0,rem;
		while(num!=0) {
			rem = num%10;
			res = res*10+rem;
			num = num/10;
		}
		if(org==res) {
			System.out.print("It is Palidorme Number");
		}else {
			System.out.print("It not Palidorme Number");
		}
	}

}
