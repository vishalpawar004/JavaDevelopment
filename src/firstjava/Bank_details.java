package firstjava;

public class Bank_details {
	static class BankAccount{
		String accountnum;
		int amount;
		
		 BankAccount(String acc,int balance){
			 accountnum = acc;
			amount  = balance;
		}
		
		void Deposit(int deposit) {
			if(amount>0) {
				amount += deposit;	
				System.out.println("Deposit Amount     :"+amount);
			}else {
				System.out.println("Deposit Amount Must be Positive");
			}
			
		
		}
		void Withdraw(int withdraw) {
			if(withdraw>0 && amount >= withdraw) {
				amount -= withdraw;
				System.out.println("Withdraw Amount    :"+amount);
			}else if(withdraw > amount) {
				System.out.println("Insufficient Amount");
			}else {
				System.out.println("Withdraw Amount must be positive");
			}
		}
		
		void Display() {
			System.out.println("Account Number      :"+accountnum);
			System.out.println("Current Balance     :"+amount);
		}
	}
	public static void main(String[] args) {
		BankAccount ba = new BankAccount("ACC45215",5000);
		ba.Display();
		ba.Deposit(2000);
		ba.Withdraw(1000);
		ba.Display();
	}

}
