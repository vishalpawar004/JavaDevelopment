package Day26;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class updateData {

	public static void  getUdatedata()  {
		Connection connection  = MySqlconn.getconnection();
		Scanner sc= new Scanner(System.in);
//		name, department, or salary of an existing employee based on their employee ID.
		try {
			System.out.println("Enter the Employee id");
			int eno = sc.nextInt();
			System.out.println("Enter the Name");
			String ename = sc.next();
			System.out.println("Enter the Departement");
			String dept = sc.next();
			System.out.println("Enter the Salary");
			double salary = sc.nextDouble();
		
			
			String query = "update Employee set ename = ? , dept = ? ,salary = ? where eno=?";
			
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(2, dept);
			ps.setString(1, ename);
			ps.setDouble(3, salary);
			ps.setInt(4, eno);
			
			int rows=ps.executeUpdate();
			
			System.out.println(rows + " records Update");
			
			ps.close();
			connection.close();
		}catch(SQLException ex) {
			System.out.println(ex.getMessage());
		}
		
	}
}
