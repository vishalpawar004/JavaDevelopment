package filehandling;

public class findword {
	public static void main(String[] args) {
		String str = "Hello that is hello vishal hello ";
		String search = "Hello";
		
		str=str.toLowerCase();
		search = search.toLowerCase();
		str.toLowerCase();
		
		
		int count = 0;
		int startIndex =0;
		int index ;
		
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
