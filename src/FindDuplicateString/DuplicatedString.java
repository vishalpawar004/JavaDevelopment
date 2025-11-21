package FindDuplicateString;

public class DuplicatedString {
	public static void main(String[] args) {
		String str = "The stack is big stack developer";
		String search = "stack";
//		str.toLowerCase();
//		str.toLowerCase(search);
		int count = 0;
		int startIndex = 0;
		int index;
		
		do {
			 index = str.indexOf(search,startIndex);
			if(index!=-1) {
				count++;
				startIndex = index+search.length();
			}
		}while(index!=-1);
		
		System.out.println(count);
		
	}
}
