package oops;

import java.util.Scanner;

public class student {
private String name;
private int roll;
double per;

public void Studentaccpet() {
	name  = "Virat";
	roll = 90;
	per = 75.2;
}

public void studentinput() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Name:");
	name = sc.next();
	System.out.println("Enter the Roll:");
	roll = sc.nextInt();
	System.out.println("Enter the Percentage");
	per = sc.nextDouble();
	}

public void studentdisplay() {
	System.out.println(name+" "+roll+" "+per+" ");
}
}
