package JDBC_Assessment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
	 private Connection con = null;

	    public Connection getConnection() {
	        try {
	          
	            String url = "jdbc:mysql://localhost:3306/java_selenium";      
	            String username = "root";
	            String password = "Mahesh@123";
	           
	            Class.forName("com.mysql.cj.jdbc.Driver");
         
	            con = DriverManager.getConnection(url, username, password);

	        } catch (ClassNotFoundException e) {
	            System.out.println("MySQL JDBC Driver not found.");
	            e.printStackTrace();
	        } catch (SQLException e) {
	            System.out.println("Database connection failed.");
	            e.printStackTrace();
	        }

	        return con;
	    }
	}

