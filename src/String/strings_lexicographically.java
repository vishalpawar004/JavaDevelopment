package String;

public class strings_lexicographically {
	public static void main(String[] args) {
		String str1 = "This is Exercise ";
        String str2 = "This is Exercise ";
        
        int result = str1.compareTo(str2);
        
        if(result<0) {
        	System.out.println(str1+" less than "+str2);
        }else if(result==0) {
        	System.out.println(str1+" is to be Equal "+str2);
        }else {
        	System.out.println(str1+" is greater than "+str2);
        }
	}
}
