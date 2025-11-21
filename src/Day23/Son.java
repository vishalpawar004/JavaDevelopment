package Day23;

public class Son extends Thread {
	Bank bank;
	public Son(Bank bank) {
		this.bank = bank;
	}
	
	public void run() {
		this.bank.withdraw(6000);
	}
	
}
