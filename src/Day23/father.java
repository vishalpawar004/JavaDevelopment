package Day23;

public class father extends Thread {
	
	Bank bank;
	
	public father(Bank bank) {
		this.bank = bank;
	}
	
	
	public void run() {
		this.bank.deposit(7000);
	}

}
