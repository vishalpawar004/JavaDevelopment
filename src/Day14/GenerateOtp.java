package Day14;

import java.util.Random;

public class GenerateOtp {
	public static int otpgenerate() {
		Random random = new Random();
		int randomnum = random.nextInt(100000);
		int otp = randomnum+100000;
		return otp;
	}

	
}
