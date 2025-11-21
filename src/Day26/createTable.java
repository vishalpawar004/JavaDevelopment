package Day26;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class createTable {

	public static void main(String[] args) throws SQLException {
		Connection connection = MySqlconn.getconnection();
		
		Statement st = connection.createStatement();
//		Employee(eno , ename, salary , dept, gender , dob)
		String query = "Create table Employee(eno int(20) PRIMARY KEY,ename varchar(50),salary numeric(50),dept varchar(50),gender char(1),dob DATE) ";
		
		st.execute(query);
		System.out.println("Table Created");
		st.close();
		connection.close();
	}
}
