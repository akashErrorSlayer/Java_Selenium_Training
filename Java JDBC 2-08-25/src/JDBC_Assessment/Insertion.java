package JDBC_Assessment;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Insertion 
{  
	
	
	public void  insertRecord() {
	 try {
		 Scanner sc= new Scanner(System.in);
		 System.out.println("Enter Employee ID: ");
         int id = sc.nextInt();
         
         System.out.println("Enter Employee Name: ");
         String name = sc.next();

         System.out.println("Enter Salary: ");
         double salary = sc.nextDouble(); 
         
         String insertString = "INSERT INTO employee (empId, empName, empSal)" +
                 "VALUES (" + id + ", '" + name + "', " + salary + ")";

		 JDBCConnection jdbcconnection= new JDBCConnection();
		 Connection con = jdbcconnection.getConnection();
		 Statement st= con.createStatement();
		 int result = st.executeUpdate(insertString);
		 System.out.println("Inserted successfully with "+result+" records.");
		
	 }
	 catch (SQLException e) {
         System.out.println("Database connection failed.");
         e.printStackTrace();
     }
	}
}

