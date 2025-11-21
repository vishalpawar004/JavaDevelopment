package Contruction;

public class studentd {
	public String name;
	private int stuid;
	private double per;
	
	public  studentd() {  //NoArgsConstructor
		this.name = "Alice";
		this.stuid = 1245;
		this.per = 52.6;
	}
	
	
	public studentd(String sname , int a , double b) {  // Parameterized Constructor
		
		this.name = sname;
		this.stuid = a;
		this.per = b;
		

	}
	public studentd(studentd stu)		// Copy Constructor
	{
		this.stuid=stu.stuid;
		this.name=stu.name;
		this.per=stu.per;
	}
	
	@Override
	public String toString() {
		return "studentd [name=" + name + ", stuid=" + stuid + ", per=" + per + "]";
	}

}
