package Day17;

import java.util.Scanner;

public class nameMessage {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Name");
		String str = sc.nextLine();
		
		try {
			if(str.contains(" ")) {
				
			throw new InvalidUsernameException("Usrname don't any space");
			
			}else {
				System.out.println("Valid username:"+str);
			}
			
		}catch(InvalidUsernameException ex ) {
			System.out.println(ex.getMessage());
		}finally{
			
		}
	}
}
