package Contruction;

public class studentmain {
	public static void main(String[] args) {
		  studentd s1 = new studentd();   // calls default constructor
		  studentd s2 = new studentd("John",258,89.5);
		  studentd s3 = new studentd(s2);
	        System.out.println(s2);
	        System.out.println(s3);
	        System.out.println(s1);
	        
	        
	        
	}

}
