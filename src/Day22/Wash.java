package Day22;

public class Wash extends Thread {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("\tWash");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				
			}
			
		}
	}
}
