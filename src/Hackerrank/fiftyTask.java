package Hackerrank;

import java.util.Calendar;
import java.util.Scanner;

public class fiftyTask {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Date:");
		int date = sc.nextInt();
		System.out.println("Enter the Month:");
		int month = sc.nextInt();
		System.out.println("Enter the Year:");
		int year = sc.nextInt();
		
		String day = findDay(date,month,year);
		System.out.println(year+":"+month+":"+date+"\nDay:"+day);
	}

	private static String findDay(int date, int month, int year) {
		Calendar cal = Calendar.getInstance();
		cal.set(year,month-1,date); // month are 0 based calendar
		String days[] = {"SUNDAY","MONDAY","TUESDAY","WEBNESDAY", "THURSDAY","FRIDAY","SATURDAY"};
		return days[cal.get(Calendar.DAY_OF_WEEK)-1];
	}

}
