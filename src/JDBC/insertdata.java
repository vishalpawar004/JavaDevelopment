package JDBC;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class insertdata {

	
	public static void main(String[] args) throws Exception {
		Connection connection=MySqlconn.getConnection();
		
		Statement st=connection.createStatement();
		
		String query="insert into emp values(3,'Anne',800.0)";
		try
		{
		int rows=st.executeUpdate(query);
		
		System.out.println(rows + " Records Inserted");

		st.close();
		connection.close();
		}
		catch(SQLException ex)
		{
			System.out.println(ex.getMessage());
		}
	}
}
