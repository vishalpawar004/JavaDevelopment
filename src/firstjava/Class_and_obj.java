package firstjava;

public class Class_and_obj {
//	Create a class Book with fields title and author. Create an object and print the book details.
	
//	Create a BankAccount class with:
//
//		Fields: accountNumber, balance
//
//		Methods: deposit(), withdraw()
//
//		Create an object and test deposit & withdraw.
	
	static class BankAccount{
		long accountNumber = 78546213;
		int balance = 50000;
		void deposit() {
			int deposit = 40000;
			System.out.println("Account Number    :"+accountNumber);
			System.out.println("Balance           :"+(balance+deposit));
			System.out.println("Deposit Amount    :"+deposit);
		}
		
		void withdraw() {
			int withdraw = 5000;
			System.out.println("Account Number    :"+accountNumber);
			System.out.println("Balance           :"+(balance - withdraw));
			
			System.out.println("Deposit Amount    :"+withdraw);
		}
	}
	
	static class Book{
		String Title = "Oracle JDK24";
		String autor = "James Gasoline";
		void details() {
			System.out.println("Book Name is  :"+Title);
			System.out.println("Autor Name is :"+autor);
		}
	}
	public static void main(String[] args) {
		Book myobj = new Book();
		BankAccount bank = new BankAccount();
		bank.deposit();
		bank.withdraw();
//		myobj.details();
	}
}
