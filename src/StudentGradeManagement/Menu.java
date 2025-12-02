package StudentGradeManagement;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {
		
		
	     Scanner input = new Scanner(System.in);

	     boolean runs = true;
	     
	     while (runs == true) {
	    	
	      System.out.println(" ");   	 
	      System.out.println("===== STUDENT GRADING SYSTEM =====");      
	      System.out.println("A - Add Student Information");
	      System.out.println("B - Compute Student Average"); 
	      System.out.println("C - Display Student Information");
	      System.out.println("D - Exit"); 
	      System.out.println("==================================");   
	      System.out.println(" ");       
	      
	      System.out.print("Enter choice: "); 
	      String choice = input.nextLine();
	      
	      
	      switch (choice) {
	      
	      case "a" , "A":  
	    	  
		      System.out.print("Enter Student Name: "); 
		      String name = input.nextLine();
		     
		      
		      System.out.print("Enter Student Number: "); 
		      int snumber = input.nextInt();      
		      input.nextLine();
		      
		      System.out.print("Enter # of Subjects: "); 
		      int subject = input.nextInt();  	  
		      input.nextLine();
		    	     
		      for (int i = 0; i < subject; i++){
		    	  System.out.print("Enter grade for subj" + (i+1) + ":");
		    	  int grade = input.nextInt();
		    	  input.nextLine();
		    	  
				} 
				
		      System.out.print("==== STUDENT SAVED ====="); 
		      
		      
		      break;
		      
	      case "b" , "B" :
	    	  
				System.out.print("Enter your average: ");
				int ave = input.nextInt();
				input.nextLine();
				
				
				if(ave < 75) {
					System.out.println("Failed");
				} else if (ave >= 75 && ave <= 100 ) {
					System.out.println("Passed");
				} else {
					System.out.println("Invalid Input");
				}
	    	  
	    	  break;
	    	  
	      case "c" , "C" :
	                
	    	  String cname = "Jannella DeGuzman" ;
	    	  int csnumber = 206873 ;
	    	  double cave = 99.9 ;
	    	  String cstatus = "Passed";
	    	  
	    	  System.out.println("Student Name: " + cname);
	    	  System.out.println("Student ID: " + csnumber);	    	  
	    	  System.out.println("Average Grade: " + cave);
	    	  System.out.println("Status: " + cstatus);
	    	  
	    	  break;
	      	
	    	  
	      case "d" , "D" :
	    	  runs = false;
	    	  System.out.println("Exit Program.. ");
	    	  break;
	      
	      
		      default:
		    	  System.out.println("Invalid Input");

	      
	      }
	      
	      
	     }
	     
	     input.close();
	}

}
