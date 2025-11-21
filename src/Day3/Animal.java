package Day3;

public interface Animal {
	void eat();
	void sleep();
	void hunt();
}

abstract class tiger implements Animal{
	public void eat() {
		System.out.println("Tiger is eating flash");
	}
	public void sleep() {
		System.out.println("Tiger is Sleep in Night");
	}
}

 class BengalTiger extends tiger{
	public void hunt() {
		System.out.println("Bengal tiger is Hunting...");
	}
	

}