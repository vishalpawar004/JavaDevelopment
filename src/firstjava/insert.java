package firstjava;

import java.util.Scanner;

public class insert {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size:");
		int n = sc.nextInt();
		System.out.println("Enter the Element:");
		int arr[] = new int[n+1];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter the Position:");
		int pos = sc.nextInt();
		pos--;
		System.out.println("Enter the value:");
		int val = sc.nextInt();
		for(int i = n;i>pos;i--) {
			arr[i] = arr[i-1];
		}
		arr[pos] = val;
		n++;
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
	}

}
