package day21;

public class beta extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getName()); //thread -1
		for(char i='A';i<'Z';i++)
			try {
				System.out.println(i);
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				
			}
	}
}
