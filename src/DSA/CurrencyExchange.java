package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class CurrencyExchange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter count of Denomination note:");
		int denominationCount = sc.nextInt();
		int currency [] = new int[denominationCount];
		System.out.println("Enter the "+denominationCount+" Currency Denomination");
		for(int i=0;i<denominationCount;i++) {
			currency[i] =sc.nextInt();
		}
		
		System.out.println("Before:"+Arrays.toString(currency));
		DSA.insertionsortC.InsertionSort(currency);
		System.out.println("After:"+Arrays.toString(currency));
		
		System.out.println("please Enter amount you wish to exchange");
		int exchangeAmount = sc.nextInt();
		
		int notes[] = new int[denominationCount];
		int totalNotes = 0;
		for(int i=0;i<currency.length;i++) {
			if(exchangeAmount>0) {
				notes[i] = exchangeAmount/currency[i];
				exchangeAmount = exchangeAmount%currency[i];
				totalNotes +=notes[i];
			}
		}
		
		for(int i=0;i<currency.length;i++) {
			
			if(notes[i]!=0)
				System.out.println(String.format("%d X %d", currency[i],notes[i]));
		}
		System.out.println("Total Notes:"+totalNotes);
	}
}
