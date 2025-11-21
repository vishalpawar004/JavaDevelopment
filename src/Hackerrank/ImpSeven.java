package Hackerrank;

public class ImpSeven {
	public static void main(String[] args) {
		
		String a = "god",b= "Dog";
		
		
		boolean check = CheckAnagrom(a,b);
		if(check) {
			System.out.println("Anagrom");
			
		}else {
			System.out.println("Not Anagrom");
		}
	}

	private static boolean CheckAnagrom(String a,String b) {
	
		a =a.toLowerCase();
		b = b.toLowerCase();
		
		if(a.length() != b.length()) {
			return false;
		}
		
		int freq[] = new int[26];// Create frequency array for 26 letter
		
		for(int i=0;i<a.length();i++) {
			freq[a.charAt(i)-'a']++;
			freq[b.charAt(i)-'a']--;
			
		}
		for(int count:freq) {
			if(count!=0) {
				return false;
			}
		}
		
		
		return true;
	}
	
	

}
