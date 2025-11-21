package Hackerrank;

public class eight {
	
	public static void main(String[] args) {
		
		String str = "He is a very very good boy, isn't he?";
		str.trim();
		String token[] = str.split("[^A-Za-z]+");
		
		if(str.length()== 0 || token.length==0) {
			System.out.println(0);
			return;
		}
		
		System.out.println(token.length);
		for(String tokens:token) {
			System.out.println(tokens);
		}
	}

}
