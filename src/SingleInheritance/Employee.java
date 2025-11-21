package SingleInheritance;

public class Employee extends Person {
	public long Salary;
	public String company;
	public String Designation;
	
	
	public Employee() {
		super();
		Salary = 200000;
		company = "Wipro";
		Designation = "Trainer";
		
	}
	
	public void  DisplayEmployee() {
		super.DisplayPerson();
			System.out.println("Salary:"+Salary+"\n Company:"+company+"\n Designation "+Designation );
			
			
	}
}
