package JDBC_Assessment;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RetriveAll {
 
	
	public void retriveRecords() {
		try {
	        String retriveString = "select * from  employee";
	        JDBCConnection jdbcconnection= new JDBCConnection();
			  Connection con= jdbcconnection.getConnection();
			  Statement st= con.createStatement();
			  ResultSet rs= st.executeQuery(retriveString);
			  while(rs.next()) {
				  System.out.println("id:"+rs.getInt("empId")+", name:"+rs.getString("empName")+", salary:"+rs.getDouble("empSal"));
			  }
			 
		}
		 catch (SQLException e) {
	         System.out.println("Database connection failed.");
	         e.printStackTrace();
	     }
	}
}
