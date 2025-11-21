package Day14;

import java.util.Scanner;

public class BankDrive2 {
	public static void main(String[] args) {
		
		Customer2[] customers = CustomerDatabase.getAllCustomer();
		
		
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Username:");
		String user = sc.next();
		System.out.println("Enter the Password:");
		String pass = sc.next();
		boolean result = false;
		for(Customer2 customer : customers) {
			
			result = customer.login(user, pass);
			if(result==true) {
				break;
			}
			}
		
		if(result) {
			hdfc  bank = new hdfc();
			int choice;
			do {
				
				System.out.println("******Menu******");
				System.out.println("1.Check balance");
				System.out.println("2.Deposit Amount");
				System.out.println("3.Withdraw Amount");
				System.out.println("4.Transfer Amount");
				System.out.println("0.Exit");
				System.out.println("*****End******");
				System.out.println("Choice");
				 choice = sc.nextInt();
				 switch(choice) {
				 case 1:
					 double balance = bank.getbalance();
					 System.out.println("Balance :"+balance);
					 break;
					 
				 case 2:
					 bank.deposit();
					 balance = bank.getbalance();
					 System.out.println("Amount Deposit Susseccfull");
					 System.out.println("Balance :"+balance);
					
					 break;
				 case 3:
					 bank.withdraw();
					 balance = bank.getbalance();
					 System.out.println("Amount Widthdraw Susseccfull");
					 System.out.println("Balance :"+balance);
					 break;
				 case 4:
					 bank.transfer();
					 balance = bank.getbalance();
					 System.out.println("Amount Transfer Susseccfull");
					 System.out.println("Balance :"+balance);
					 break;
				 case 0:
					 System.exit(0);
				default:
					System.out.println("Invalid Input");
					
				 }
			
			}while(choice!=0);
			
		}else {
			System.out.println("Enter the Valid Username and Password");
		}
	}
}
