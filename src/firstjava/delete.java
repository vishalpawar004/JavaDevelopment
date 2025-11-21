package firstjava;

import java.util.Scanner;

public class delete {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size:");
		int n = sc.nextInt();
		System.out.println("Enter the Element:");
		int arr[] = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();		
			}
		System.out.println("Enter the Position");
		int pos = sc.nextInt();
		pos--;
		for(int i=pos;i<n-1;i++) {
			arr[i] = arr[i+1];
		}
		for(int i=0;i<n-1;i++) {
			System.out.println(arr[i]);
		}
	}

}
