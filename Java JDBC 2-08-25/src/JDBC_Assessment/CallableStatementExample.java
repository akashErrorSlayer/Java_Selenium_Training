package JDBC_Assessment;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class CallableStatementExample {
      
	public static void main(String[] args) throws ClassNotFoundException {
		Connection con=null;
		 Scanner sc=new Scanner(System.in);
		try {
			   String url="jdbc:mysql://localhost:3306/java_selenium";
   
		       String username = "root";   
		       
		       String password = "Mahesh@123";
		       
		       Class.forName("com.mysql.cj.jdbc.Driver");
		        
		       con = DriverManager.getConnection(url, username, password);
		       CallableStatement cstmt = con.prepareCall("{call myProcedure(?, ?, ?)}");
		       
		       System.out.println("enter the size:");
		       int size=sc.nextInt();
		       for(int i=0;i<size;i++){
		    	   System.out.println("enter name:");
		    	   String str= sc.next();
		    	   System.out.println("enter salary:");
		    	  double sal= sc.nextDouble();
		    	   System.out.println("enter id:");
		    	   int id= sc.nextInt();
		    	   cstmt.setString(1, str);
			       cstmt.setDouble(2,sal);
			       cstmt.setInt(3, id);
			       cstmt.execute();
			       System.out.println(" 1 Row inserted ....");
		       }
		       
//		       cstmt.setString(1, "Harry");
//		       cstmt.setInt(2, 2000);
//		       cstmt.setInt(3, 101);
//		       cstmt.execute(); 
//		       
//		       cstmt.setString(1, "Tom");
//		       cstmt.setInt(2, 6000);
//		       cstmt.setInt(3, 102);
//		       cstmt.execute(); 
//		       
//		       cstmt.setString(1, "Alex");
//		       cstmt.setInt(2, 5000);
//		       cstmt.setInt(3, 103);
//		       
//		       cstmt.execute();
		       
		 	}
		     catch(SQLException se){
		    	 
		    	 se.printStackTrace();
		     }
		 	

	}

}
