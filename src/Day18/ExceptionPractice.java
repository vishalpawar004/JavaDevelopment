package Day18;

public class ExceptionPractice {

	public static void main(String[] args) {
		String sentence = "My name is Alice is have 2 brother & 1 sister I am 11 year old";
		String word[] = sentence.split(" ");
		int countInt =0;
		
		
			for(String words:word) {
				try {
					int n1 = Integer.parseInt(words);
					countInt++;
				}catch(NumberFormatException e1) {
					
				}
			}
			System.out.println("Number of Interger:"+countInt);
		

	}

}
