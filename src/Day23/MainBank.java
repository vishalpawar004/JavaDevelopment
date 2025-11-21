package Day23;

public class MainBank {
	
	public static void main(String[] args) {
		Bank bank = new Bank(5000);
		Son thread2 = new Son(bank);
		father thread1 = new father(bank);
		
		
		thread1.start();
		thread2.start();
	}

	
}
