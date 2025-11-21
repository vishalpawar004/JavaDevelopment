package Day20;

import java.io.Serializable;

public class students  implements Serializable {
	
	String name = "Someshware";
	private int roll = 45;
	private double per = 82.5;
	
	public students(String name,int roll,double per) {
		this.name = name;
		this.roll = roll;
		this.per = per;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	@Override
	public String toString() {
		return "students [name=" + name + ", roll=" + roll + ", per=" + per + "]";
	}
	
	

}
