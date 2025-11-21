package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySqlconn {
	
			public static Connection getConnection() throws Exception {
				Connection connection = null;
				try {
					String jdbcDriver = "com.mysql.cj.jdbc.Driver"; 
			        String username = "root";
			        String password = "";
			        String databaseUrl = "jdbc:mysql://localhost:3306/";
			        String databaseName = "javafileconn";
			       

			        Class.forName(jdbcDriver);
					connection = DriverManager.getConnection(databaseUrl+databaseName, username, password);
					System.out.println("Connection ");
			        
				}catch(Exception e) {
					System.out.println(e.getMessage());
				}
				
		        return connection;
				
			}
			
}
