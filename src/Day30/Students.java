package Day30;

public class Students implements Comparable<Students>{
	public int roll;
	public String name;
	public double per;
	
	
	Students(){};
	
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	public Students(int roll, String name, double per) {
		
		this.roll = roll;
		this.name = name;
		this.per = per;
	}
	@Override
	public String toString() {
		return "Students [roll=" + roll + ", name=" + name + ", per=" + per + "]";
	}

	@Override
	public int compareTo(Students s1) {
		if(this.getRoll()>s1.getRoll()) {
			return 1;
		}else if(this.getRoll()<s1.getRoll()) {
			return -1;
		}else {
			return 0;
		}
		
	}
	

}
