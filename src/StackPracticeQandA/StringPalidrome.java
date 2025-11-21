package StackPracticeQandA;

import java.util.Stack;

public class StringPalidrome {
	public static void main(String[] args) {
		Stack<Character> stack = new Stack<>();
		String str = "mada";
		int flag=0;
		for(char ch:str.toCharArray()) {
			stack.push(ch);
			
		}
		for(char ch:str.toCharArray()) {
			char s = stack.pop();
			if(ch!=s) {
				flag =1;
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
