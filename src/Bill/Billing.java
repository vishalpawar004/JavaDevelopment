package Bill;

import java.util.Scanner;

public class Billing {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Name:");
		String name = sc.next();
		System.out.println("Enter the Date Booking:");
		String date = sc.next();
		System.out.println("Enter the Playing Time:");
		String time = sc.next();
		System.out.print("-----------------------------\n");
		System.out.println("Choice the Option");
		System.out.println("1.Cricket");
		System.out.println("2.Tennis");
		System.out.println("3.Football");
		System.out.println("4.Hockey");
		System.out.println("Chooice the One of option");
		int n = sc.nextInt();
		switch(n) {
		case 1:
			System.out.println("-------------Bill---------------");
			System.out.println("Customer Name:"+name);
			System.out.println("Date of Play"+date);
			System.out.println("Time of Playing"+time);
			System.out.println("Turf Type: Cricket");
			System.out.println("Price:700");
			break;
		case 2:
			System.out.println("-------------Bill---------------");
			System.out.println("Customer Name:"+name);
			System.out.println("Date of Play"+date);
			System.out.println("Time of Playing"+time);
			System.out.println("Turf Type: Tennis");
			System.out.println("Price:1000");
			break;
		case 3:
			System.out.println("-------------Bill---------------");
			System.out.println("Customer Name:"+name);
			System.out.println("Date of Play:"+date);
			System.out.println("Time of Playing:"+time);
			System.out.println("Turf Type: Football");
			System.out.println("Price:1500");
			break;
		case 4:
			System.out.println("-------------Bill---------------");
			System.out.println("Customer Name:"+name);
			System.out.println("Date of Play:"+date);
			System.out.println("Time of Playing:"+time);
			System.out.println("Turf Type: Hockey");
			System.out.println("Price:1200");
			break;
		case 0:
			System.out.println("Shittdown the Internet");
			System.exit(n);
			
		default:
			System.out.println("INvalid Enter");
		}
	}

}
