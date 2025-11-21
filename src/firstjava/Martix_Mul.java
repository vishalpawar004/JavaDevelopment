package firstjava;
import java.util.Scanner;
public class Martix_Mul {
	public static void main(String []args) {
		int[][] arr =new int[2][2];
		int[][] brr = new int[2][2];
		int[][] crr = new int[][]{{0,0},{0,0}};
		Scanner sc= new Scanner(System.in);
		System.out.println("First matrix:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Second Matrix:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				brr[i][j] = sc.nextInt();
			}
		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				for(int k=0;k<2;k++) {
					crr[i][j] += arr[i][k] * brr[k][j];
				}
			}
			
		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print("|"+crr[i][j]+"|");
			}
			System.out.println();
		}
	}

}
