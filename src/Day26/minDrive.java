package Day26;

import java.util.Scanner;

public class minDrive {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("************************** ");
		System.out.println("1.Insert Data");
		System.out.println("2.Update Data");
		System.out.println("3.Read Data");
		System.out.println("4. Delete Data");
		System.out.println("************************** ");
		System.out.println("Enter the your Option");
		int a = sc.nextInt();
		
		switch(a) {
		case 1:
			InsertMultipledata.getInsert();
			break;
			
		case 2:
			updateData.getUdatedata();
			break;
			
		case 3:
			ReadData.getReaddata();
			break;
		
		case 4:
			deletedata.getDeleteData();
			break;
		default:
			System.out.println("Invalid option");
			break;
		}
		
		
	}
}
