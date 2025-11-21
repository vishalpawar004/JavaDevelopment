package day21;

public class Alpha implements Runnable {
	
	public Alpha() {}
	public void run() {
		for(int i=1;i<25;i++) {
//			System.out.println(i);
			try {
				System.out.println(i);
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				
			}
		}
		System.out.println(Thread.currentThread().getName());  //thread -0
	}
}
