package oops;

import java.util.Scanner;

public class StudentObjectArray {
	public static void main(String[] args) {
		student batch[] = new student[3];
		Scanner sc = new Scanner(System.in);
		
		for(int i=0;i<batch.length;i++) {
			batch[i] = new student();	
		}
		
		for(int i=0;i<batch.length;i++) {
			batch[i].studentinput();
		}
		for(int i=0;i<batch.length;i++) {
			batch[i].studentdisplay();
		}
		double sum =0;
		for(int i=0;i<batch.length;i++) {
			sum += batch[i].per;
		}
		System.out.println("Avg:"+sum/batch.length);
	}
}
