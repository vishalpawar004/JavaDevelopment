package SingleInheritance;

public class Person {
	public String ename;
	private int IdAdd;
	private String email;
	
	public  Person() {
		ename = "John";
		IdAdd = 159;
		email = "john@258";
		
	}
	
	public Person(String n, int id , String em) {
		ename = n;
		IdAdd = id;
		email = em;
		
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public int getIdAdd() {
		return IdAdd;
	}

	public void setIdAdd(int idAdd) {
		IdAdd = idAdd;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void DisplayPerson() {
		System.out.println("Name"+ename+" \n ID:"+IdAdd+"\n Email:"+email);
	}

	
	
	
//	public String toString() {
//		return "Person [ename=" + ename + ", IdAdd=" + IdAdd + ", email=" + email + "]";
//	}
//	
	
}
