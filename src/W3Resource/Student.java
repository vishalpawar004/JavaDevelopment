package W3Resource;

public class Student {
	
	public int age;
	public String name;
	public double per;
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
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
	Student(){}
	public Student(int age, String name, double per) {
		
		this.age = age;
		this.name = name;
		this.per = per;
	}
	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + ", per=" + per + "]";
	}
	

}
