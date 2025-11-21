package Day18;

public class Student {
	String sname;
	Student(String sname) throws Exception 
	{
		if(sname == "" || sname == null) {
			throw new Exception("Invalid Name");
			
		}else {
			this.sname = sname;
		}
		
		
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + "]";
	}
	
}
