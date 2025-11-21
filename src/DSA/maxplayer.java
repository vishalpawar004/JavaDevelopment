package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class maxplayer {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Number of Participated in Team IPL:");
		int n = sc.nextInt();
		int country[] = new int[n];
	
		for(int i=0;i<n;i++	) {
			
			System.out.println("Enter "+(i+1)+" team total player:");
			country[i] = sc.nextInt();
		}
		
		System.out.println("Total Palyer in Each Country:"+Arrays.toString(country));
		System.out.println("Enter The Team Size:");
		int teamsize = sc.nextInt();
		int sum =0,res = 0;
		 if (teamsize > n) {
	            System.out.println("Not enough different countries. Maximum possible teams = 0");
	            return;
	        }
		
		if(teamsize == n) {
			int min = country[0];
			for(int i=0;i<teamsize;i++){
				if(country[i]<min) {
					min = country[i];
				}
				
			}	
			 res = min;
			 
		}
		else if(teamsize<n) {
			for(int i=0;i<n;i++) {
				 sum += country[i];
			}
			 res  = sum/teamsize;
			
		}
		System.out.println("Maximum possible teams:"+ res);
		
	}

}
