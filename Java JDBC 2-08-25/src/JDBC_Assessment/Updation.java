package JDBC_Assessment;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Updation {
  public void updateRecord() {
	  try {
		  Scanner sc = new Scanner(System.in);
	        System.out.println("Enter employee ID to update: ");
	        int id = sc.nextInt();

	        System.out.println("Enter updated name: ");
	        String name = sc.next();

	        System.out.println("Enter updated salary: ");
	        double salary = sc.nextDouble();
	        
	      String updateString = "UPDATE employee SET empName='" + name + "', empSal=" + salary + " WHERE empId=" + id;
		  JDBCConnection jdbcconnection= new JDBCConnection();
		  Connection con= jdbcconnection.getConnection();
		  Statement st= con.createStatement();
		  st.executeUpdate(updateString);
		  System.out.println("employee updated sucessfully");

;	  }
	  catch (SQLException e) {
	         System.out.println("Database connection failed.");
	         e.printStackTrace();
	     }
  }
}
