package firstjava;
import java.util.Scanner;

public class matrix {
	public 	static void main(String []args) {
		Scanner sc= new Scanner(System.in);
		int[][] arr = new int[2][2];
		int[][] brr = new int[2][2];
		int[][] crr= new int[2][2];
		System.out.print("Enter the Number Arr:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr[i][j] = sc.nextInt();
			}
			
			}
		System.out.print("Enter the Number Brr:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				brr[i][j] = sc.nextInt();
			}
			
			}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				crr[i][j] =brr[i][j]+arr[i][j];
			}
			
			}
//		System.out.println("Matrix:1");
//		for(int i=0;i<2;i++) {
//			for(int j=0;j<2;j++) {
//				System.out.print("|"+arr[i][j]+"|");
//			}
//			System.out.println();
//		}
//		System.out.println("Matrix:2");
//		
//		for(int i=0;i<2;i++) {
//			for(int j=0;j<2;j++) {
//				System.out.print("|"+brr[i][j]+"|");
//			}
//			System.out.println();
//		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print("|"+crr[i][j]+"|");
			}
			System.out.println();
		}
		
	}
}
