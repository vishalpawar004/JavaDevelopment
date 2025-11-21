package JDBC;

import java.sql.Connection;
import java.sql.Statement;

public class createtable {
	public static void main(String[] args) throws Exception {
		
		Connection connection=MySqlconn.getConnection();
		
		
		
		Statement st=connection.createStatement();
		
		String query="CREATE TABLE emp(\r\n"
				+ "eno int( 5 ) PRIMARY KEY ,\r\n"
				+ "ename varchar( 10 ) ,\r\n"
				+ "sal numeric( 6, 2 )\r\n"
				+ ");";
		
		st.execute(query);
		
		System.out.println("Table Created");
	
		st.close();
		connection.close();
		
	}
}
