package Day26;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;



public class ReadData {
	public static void getReaddata()  {
		Connection connection = MySqlconn.getconnection();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Eno form Read Data");
		int eno = sc.nextInt();
		
		String query = "Select ename,salary,dept,dob from Employee where eno=?";
		
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, eno);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println(" Name:"+rs.getString(1)+"\n"+ " Salary:"+ rs.getDouble(2)+"\n"+ " Department:"+rs.getString(3)+"\n"+ " DOB:"+rs.getString(4) );
				
				ps.close();
				connection.close();
			}
		}catch( SQLException ex) {
			System.out.println(ex.getMessage());
		}
	}

}
