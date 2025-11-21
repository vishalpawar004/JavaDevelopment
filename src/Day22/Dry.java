package Day22;

public class Dry extends Thread{
	
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("\t \tDry");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				
			}
			
		}
	}



}
