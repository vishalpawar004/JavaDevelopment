package Day26;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertMultipledata {
	
	static public void getInsert()   {
		
		Connection connection = MySqlconn.getconnection();
		PreparedStatement ps = null;
		Scanner sc=new Scanner(System.in);
		
//		Employee(eno , ename, salary , dept, gender , dob)
	
		
		
		System.out.println("How Employee want to enter ");
		int t = sc.nextInt();
		
		try {
			for(int i=1;i<=t;i++) {
				System.out.println("Enter the Employee Id:");
				int eno = sc.nextInt();
				System.out.println("Enter the Employee Name");
				String ename = sc.next();
				System.out.println("Enter the Employee Salary");
				double salary = sc.nextDouble();
				System.out.println("Enter the Employee Department");
				String dept = sc.next();
				System.out.println("Enter the Employee Gender ('F'Female or 'M' Male)");
				String gender = sc.next();
				System.out.println("Enter the Employee Date of BOD(year-month-date)");
				String dob = sc.next();

				
				String query="INSERT INTO Employee (eno , ename, salary , dept, gender , dob) VALUES (?, ?, ?, ?, ?, ?)";
				
				 ps=connection.prepareStatement(query);
				
				ps.setInt(1,eno);
				ps.setString(2,ename);
				ps.setDouble(3, salary);
				ps.setString(4,dept);
				ps.setString(5,gender);
				ps.setString(6, dob);
			
				
				int rows=ps.executeUpdate();
				
				System.out.println(rows + " records inserted");
				
			}
			ps.close();
			connection.close();
		
		}catch(SQLException ex) {
			System.out.println(ex.getMessage());
			
		}
	
	
	}

}
