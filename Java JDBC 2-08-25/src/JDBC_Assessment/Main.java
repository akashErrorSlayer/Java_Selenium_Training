package JDBC_Assessment;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Insertion insertion= new Insertion();
		Updation update= new Updation();
		Delete delete= new Delete();
		RetriveAll retrive= new RetriveAll();
		 System.out.println("--------------------Employee Menu--------------");
         System.out.println("1. Insert a new Record");
         System.out.println("2. Delete a record");
         System.out.println("3. Update the record");
         System.out.println("4. Display all the records");
         System.out.println("5. Exit");
         Scanner sc = new Scanner(System.in);
	     System.out.println("Enter choice: ");
	      int choice = sc.nextInt();
         while(choice>=1 && choice<=5) {
        	 switch (choice) {
             case 1:
                 insertion.insertRecord();
                 break;
             case 2:
                 delete.deleteRecord();
                 break;
             case 3:
                 update.updateRecord();
                 break;
             case 4:
            	 retrive.retriveRecords();
                 break;
             case 5:
            	System.out.println("exit");
                 break;
                 
         }
        	 System.out.println("Enter choice: ");
   	       choice = sc.nextInt();
		
		
	}
	}
	
}
