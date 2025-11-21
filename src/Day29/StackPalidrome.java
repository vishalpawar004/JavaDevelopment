package Day29;

import java.util.Stack;

public class StackPalidrome {
	
	public static void main(String[] args) {
		Stack<Character> stack = new Stack<>();
		String input = "madam";
		
		for(char ch:input.toCharArray()) {
			stack.push(ch);
			
		}
		int flag =0;
		for(char ch:input.toCharArray()) {
			char s = stack.pop();
			if(ch!=s) {
				flag=1;
				break;
			}
		}
		if(flag==0) {
			System.out.println("Palidrome");
		}else {
			System.out.println("Not Palidrome");
		}
		
	}
}
