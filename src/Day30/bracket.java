package Day30;

import java.util.Stack;

public class bracket {
	public static void main(String[] args) {

		String input = "{()}";
		if(input.length()%2==0) {

			boolean result = checkbracket(input);

			if (result) {
				System.out.println("Well formed");
			} else {
				System.out.println("Not well formed");
			}
		}else {
			System.out.println("Invalid Input");
		}
	}

	private static boolean checkbracket(String input) {
		Stack<Character> stack = new Stack();

		for (char a : input.toCharArray()) {
			if (a == '(' || a == '[' || a == '{') {
				stack.push(a);
				continue;
			}
			if(stack.isEmpty()) {
				return false;
			}
			char b;
			switch (a) {
			case ')':
				b = stack.pop();
				if (b != '(') {
					return false;
				}
				break;
			case ']':
				b = stack.pop();
				if (b != '[') {
					return false;
				}
				break;
			case '}':
				b = stack.pop();
				if (b != '{') {
					return false;
				}
				break;
			}
		}
		return stack.isEmpty();
	}
}
