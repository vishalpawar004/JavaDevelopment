package Practice;

public class palidrome {

	public static void main(String[] args) {
		int n = 121, rem , res =0;
		int org = n;
		while(n!=0) {
			rem = n%10;
			res = res*10+rem;
			n = n/10;
		}
		if(org==res) {
			System.out.println("Palidrome");
		}else {
			System.out.println("not Palidrome");
		}
	}

}
 
 
 
 
 
 