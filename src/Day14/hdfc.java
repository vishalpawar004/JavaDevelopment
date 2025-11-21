package Day14;

import java.util.Scanner;

public class hdfc implements service{

	double balance = 50000;
	Scanner sc = new Scanner(System.in);
	@Override
	public double getbalance() {
	
		return this.balance;
	}

	@Override
	public void deposit() {
		System.out.println("Enter the Deposit Amount");
		double deposit = sc.nextDouble();
		if(deposit>0) {
			this.balance +=deposit;
			
		}else {
			System.out.println("Please Enter the Sufficient Amount");
		}
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter the Withdraw Amount");
		double withdraw = sc.nextDouble();
		if(balance>withdraw && withdraw>0) {
			this.balance -=withdraw;
		}else {
			System.out.println("Please Enter the Sufficient Amount");
		}
		
	}

	public void transfer() {
		GenerateOtp otp = new GenerateOtp();
		int otpsms = otp.otpgenerate();
		System.out.println("Otp Number:"+otpsms);
		System.out.println("Enter the Otp");
		int userotp = sc.nextInt();
		if(userotp == otpsms) {
			System.out.println("Enter the Transfer Amount");
			double transfer = sc.nextDouble();
		
			if(balance>transfer && transfer>0) {
				balance -= transfer;
			}else {
				System.out.println("Enter the Sufficient Amount");
			}
		}else {
			System.out.println("Valid Otp Number");
		}
		
	}

	


	
}
