package jdbcconn;

import java.sql.*;

public class StudentTable {


	public static void main(String[] args) {
		 String url  = "jdbc:mysql://localhost:3306/Java_Selenium";
		 
	     String username = "root";
	 
	     String password = "Mahesh@123";
	     
//	     String createTable = "CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), age INT, gender VARCHAR(10), email VARCHAR(100), phone BIGINT, address VARCHAR(100), branch VARCHAR(50), cgpa DECIMAL(4,2), is_placed BOOLEAN)";
//
//	     
//	     try {
//	    	  
//	           Class.forName("com.mysql.cj.jdbc.Driver");
//	           Connection c = DriverManager.getConnection( url, username, password);    
//	           Statement st = c.createStatement();         
//	           st.executeUpdate(createTable);
//	           System.out.println("Table created.");
//	       }
//	     catch (ClassNotFoundException e) {
//	           System.err.println("JDBC Driver not found: " + e.getMessage());
//	                            
//	       }
//	       catch (SQLException e) {
//	           System.err.println("SQL Error: " + e.getMessage());
//	                             
//	       }
//	     
//	     
//	     String query = "INSERT INTO student VALUES "
//	    	        + "(1001, 'Eleven', 20, 'Female', 'eleven@hawkins.com', 9876543210, 'Hawkins', 'CSE', 8.1, true),"
//	    	        + "(1002, 'Wednesday', 21, 'Female', 'wednesday@nevermore.com', 9876543211, 'Jericho', 'ECE', 8.6, false),"
//	    	        + "(1003, 'Mike', 22, 'Male', 'mike@hawkins.com', 9876543212, 'Hawkins', 'EEE', 7.9, true),"
//	    	        + "(1004, 'Enid', 20, 'Female', 'enid@nevermore.com', 9876543213, 'Jericho', 'MECH', 9.0, true),"
//	    	        + "(1005, 'Lucas', 23, 'Male', 'lucas@hawkins.com', 9876543214, 'Hawkins', 'CSE', 6.8, false),"
//	    	        + "(1006, 'Xavier', 21, 'Male', 'xavier@nevermore.com', 9876543215, 'Jericho', 'CIVIL', 7.5, true),"
//	    	        + "(1007, 'Dustin', 22, 'Male', 'dustin@hawkins.com', 9876543216, 'Hawkins', 'CSE', 8.3, true),"
//	    	        + "(1008, 'Bianca', 20, 'Female', 'bianca@nevermore.com', 9876543217, 'Jericho', 'IT', 8.0, false),"
//	    	        + "(1009, 'Will', 24, 'Male', 'will@hawkins.com', 9876543218, 'Hawkins', 'EEE', 7.4, true),"
//	    	        + "(1010, 'Tyler', 22, 'Male', 'tyler@nevermore.com', 9876543219, 'Jericho', 'CSE', 9.2, false)";
//
//
//	    	try {	
//	    		      
//	    	           Connection c = DriverManager.getConnection( url, username, password);    
//	    	           Statement st = c.createStatement();         
//	    	           int count = st.executeUpdate(query);    
//	    	           System.out.println("Number of rows affected by this query: "  + count);
//	    	           st.close();
//	    	           c.close();
//	    	           System.out.println("Connection closed.");
//	    	       }
//	    	       catch (SQLException e) {
//	    	           System.err.println("SQL Error: " + e.getMessage());
//	    	                             
//	    	       }
//	    	String deletestd = "DELETE FROM student WHERE id IN (2, 4)";
//	    	try {	
// 	           Connection c = DriverManager.getConnection( url, username, password);    
// 	           Statement st = c.createStatement();         
// 	           st.executeUpdate(deletestd);    
// 	           System.out.println("row is deleted ");
// 	           st.close();
// 	           c.close();
// 	           System.out.println("Connection closed.");
// 	       }
// 	       catch (SQLException e) {
// 	           System.err.println("SQL Error: " + e.getMessage());
// 	                             
// 	       }
//	    	
//	    	String updatestd = "UPDATE student SET name='Jonathan', cgpa=7.3, is_placed=true WHERE id=5";
//	    	try {	
//	 	           Connection c = DriverManager.getConnection( url, username, password);    
//	 	           Statement st = c.createStatement();         
//	 	            st.executeUpdate(updatestd);    
//	 	           System.out.println("row is updated ");
//	 	           st.close();
//	 	           c.close();
//	 	           System.out.println("Connection closed.");
//	 	       }
//	 	      
//	 	       catch (SQLException e) {
//	 	           System.err.println("SQL Error: " + e.getMessage());
//	 	                             
//	 	       }
//	    	
//	    	String printstmnt= "select * from student";
//	    	
//	    	try {
//	    		Connection c = DriverManager.getConnection( url, username, password);    
//	 	        Statement st = c.createStatement();  
//	 	        ResultSet rs=st.executeQuery(printstmnt);
//	 	        while(rs.next()) {
//	 	        	System.out.println("id: "+rs.getInt("id")+",name: "+rs.getString("name")+",cgpa "+rs.getDouble("cgpa"));
//	 	        }
//	    	}
//	         catch(SQLException ex) {
//		      ex.printStackTrace();
//	         }
  
	    	
//	    	String prepared_statment="INSERT INTO employee (empId,empName, empSal) VALUES (?,?,?)";
//	    	
//	    	 try (
//	    	           Connection c = DriverManager.getConnection(url, username, password);
//	    	           PreparedStatement pstmt = c.prepareStatement(prepared_statment);
//	    	       ) 
//	    	 {
//	    	           
//	    		    pstmt.setInt(1, 1001);             
//	    		    pstmt.setString(2, "a");          
//	    		    pstmt.setDouble(3, 23456);  
//	    		    pstmt.setInt(1, 1002);             
//	    		    pstmt.setString(2, "b");          
//	    		    pstmt.setDouble(3, 23454);  
//	    	          
//	    	        int rowsInserted = pstmt.executeUpdate();
//	    	        System.out.println(rowsInserted + " row(s) inserted.");
//	    	 
//	    	       } catch (SQLException e) {
//	    	          e.printStackTrace();
//	    	       }
	    	   
	    	 String selectSQL = "SELECT * FROM employee WHERE empName= ?";
	    	 
	    	 try 
	    	 {
	    		 Connection c = DriverManager.getConnection(url, username, password);       
	    		 PreparedStatement pstmt = c.prepareStatement(selectSQL);
	    		 pstmt.setString(1, "a");
	    		  
	    		 ResultSet rs = pstmt.executeQuery();
	    		 while (rs.next()) {
	    		   System.out.println("Id: " + rs.getInt("empId")+",Name: " + rs.getString("empName")+",Salary: " + rs.getDouble("empSal"));
	    		 }
	    	          
	    	       } catch (SQLException e) {
	    	          e.printStackTrace();
	    	       }
	}
}
