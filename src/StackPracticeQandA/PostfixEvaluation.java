package StackPracticeQandA;

import java.util.Stack;

public class PostfixEvaluation {
	public static void main(String[] args) {
		String str = "231*+9-";
		int result = isExpress(str);
		System.out.println(result);
	}

	private static int isExpress(String str) {
		Stack<Integer> stack = new Stack();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(Character.isDigit(ch)) {
				stack.push(ch - '0');
			}else {
				int value1 = stack.pop();
				int value2 = stack.pop();
				
				switch(ch) {
				case '+':
					stack.push(value1+value2);
					break;
				case '-':
					stack.push(value1-value2);
					break;
				case '*':
					stack.push(value1*value2);
					break;
				case '/':
					stack.push(value1/value2);
					break;
				}
			}
		}
		return stack.pop();
	}
}
