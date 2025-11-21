package StackPracticeQandA;

import java.util.Stack;

public class DecmailToBInary {

	public static void main(String[] args) {
//		Convert Decimal to Binary using Stack
//
//		Input: 10
//
//		Output: 1010
//		(Hint: repeatedly divide by 2, push remainders, then pop to form binary.)
		
		Stack<Integer> stack = new Stack<>();
		
		int num = 12;
		int rem =0;
		
		while(num>0) {
			rem = num%2;
			stack.push(rem);
			num = num/2;
		}
		
		while(!stack.isEmpty()) {
			System.out.println(stack.pop());
			
		}
		
		
	}
}
