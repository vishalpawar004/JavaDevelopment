package Day33;

import java.util.Arrays;

public class Anagram {
	
	public static void main(String[] args) {
		String str = "mean";
		String str2 = "neam";
		
		char arr[] = str.toCharArray();
		char arr2[] = str.toCharArray();
		
		Arrays.sort(arr);
		Arrays.sort(arr2);
		
		String s11 = new String(arr);
		String s22 = new String(arr2);
		if(s11.equals(s22)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
		
	}

}
