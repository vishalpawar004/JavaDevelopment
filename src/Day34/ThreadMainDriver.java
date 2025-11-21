package Day34;

public class ThreadMainDriver {

	public static void main(String[] args) {
		Runnable runnable1 = ()->{
			for(char i='A';i<='Z';i++) {
				System.out.println("\t"+i);
			}
			
		};
		
		Runnable runnable2 =()->{
			for(int i=1;i<=26;i++) {
				System.out.println(i);
			}
		};
		
		Thread thread1 = new Thread(runnable1);
		thread1.start();
		
		Thread thread2 = new Thread(runnable2);
		thread2.start();
	}
}
