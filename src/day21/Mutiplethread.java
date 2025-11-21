package day21;

public class Mutiplethread {
	public static void main(String[] args) {
		Alpha thread1 = new Alpha();
		beta thread2 = new beta();
//		thread1.start();
		thread2.start();
//		thread1.run();
		
		Thread tx = new Thread(thread1);
		tx.start();
		
//		for(char i='a';i<'z';i++) {
//			System.out.println("\n"+i);
//			
//		}
		
		
		
		System.out.println(Thread.currentThread().getName()); //Thread-main
	}
}
