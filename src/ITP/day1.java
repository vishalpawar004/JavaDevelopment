package ITP;

public class day1 {
	public static void main(String[] args) {
//			int a=23;
//			int b=34;
//			System.out.println("Before a="+a+",b="+b);
//			int temp;
//			temp=a;
//			a=b;
//			b=temp;
//			
		
//			
			
			
			int even=0;
			int odd=0;
			long number = 8916134714L;
			while(number >0 ) {
				long Digit = number%10;
				if(Digit%2==0) {
					even++;
				}else {
					odd++;
				}
				number = number/10;
			}
			System.out.println("Even Number:"+even);
			System.out.println("Odd Number:"+odd);
			
			if(even>odd) {
				System.out.println("Even is Byes");
				
			}else if(even<odd) {
				System.out.println("Odd is Byes");
			}else {
				System.out.println("Netrual");
			}
			
	}

}
