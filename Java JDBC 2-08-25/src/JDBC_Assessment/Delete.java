package JDBC_Assessment;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Delete {

	
	public void deleteRecord() {
		try {
			Scanner sc = new Scanner(System.in);
	        System.out.println("Enter employee ID to delete: ");
	        int id = sc.nextInt();
	        String deleteString = "DELETE from  employee WHERE empId=" + id;
	        JDBCConnection jdbcconnection= new JDBCConnection();
			  Connection con= jdbcconnection.getConnection();
			  Statement st= con.createStatement();
			  st.executeUpdate(deleteString);
			  System.out.println("employee deleted sucessfully");
		}
		 catch (SQLException e) {
	         System.out.println("Database connection failed.");
	         e.printStackTrace();
	     }
	}
}
