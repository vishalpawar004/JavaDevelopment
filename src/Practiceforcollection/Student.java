package Practiceforcollection;

public class Student  {
	
	public String name;
	public int roll;
	public double per;
	Address address;
	
	public Student(int r, String n, double p) {
		this.name = n;
		this.per = p;
		this.roll = r;
	}
		
	
	
	public Student(int r, String n, double p,Address ad) {
		this.name = n;
		this.per = p;
		this.roll = r;
		this.address = ad;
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
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", roll=" + roll + ", per=" + per + ", address=" + address + "]";
	}
	

}
