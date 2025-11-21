package Day26;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class deletedata {
	public static void getDeleteData()  {
		Connection connection = MySqlconn.getconnection();
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Eno");
		int eno = sc.nextInt();
		
		try {
			String query = "Delete from Employee where eno=?";
			
			
	
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, eno);
			int rows = ps.executeUpdate();
			
			
			System.out.println(rows+" Record is Delete");
			ps.close();
			connection.close();
		}catch(SQLException ex) {
			System.out.println(ex.getMessage());
		}
	}

}
