package firstjava;

public class String_Duplicate {

	public static void main(String[] args) {
		String str[] = {"abs","bib","abs","git","bib"};
		for(int i =0;i<str.length;i++) {
			for(int j=i+1;j<str.length;j++) {
				if(str[i].equals(str[j]) &&(i != j)) {
					System.out.println("Duplicate Element:"+ str[i]);
				}
			}
			
		}
	}
}
