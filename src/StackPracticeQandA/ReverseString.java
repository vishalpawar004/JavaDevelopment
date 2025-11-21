package StackPracticeQandA;


import java.util.Stack;

public class ReverseString {

	public static void main(String[] args) {
		Stack<Character> stack = new Stack<>();
			String input = "JAVA";
			String org = input;
			
			for(char ch:input.toCharArray()) {
				stack.push(ch);
			}
			
			String reverse = "";
			while(!stack.isEmpty()) {
				reverse +=stack.pop();
			}
			
			
		System.out.println(reverse);
			
			
	}
}
