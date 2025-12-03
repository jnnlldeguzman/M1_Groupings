package StudentGradeManagement;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {
		
		
	     Scanner input = new Scanner(System.in);

	     
   	     String name = "" ;
   	     int snumber = 0 ;
   	     int subject = 0 ;
   	     double ave = 0 ;
   	     String status = "";
	     boolean runs = true;
	     double [] grade = null;
	     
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
		      name = input.nextLine();
		     
		      
		      System.out.print("Enter Student Number: "); 
		      snumber = input.nextInt();      
		      input.nextLine();
		      
		      System.out.print("Enter # of Subjects: "); 
		      subject = input.nextInt();  	  
		      input.nextLine();
		    	
		      grade = new double[subject];
		      
		      for (int i = 0; i < subject; i++){
		    	  System.out.print("Enter grade for subj" + (i+1) + ":");
		    	  grade [i] = input.nextDouble();
		    	  input.nextLine();
		    	  
				} 
				
		      System.out.print("==== STUDENT SAVED ====="); 
		      
		      
		      break;
		      
	      case "b" , "B" :
	    	  
	    	 
	    	  
	    	   double total = 0;
	    	  
	     for (int z = 0; z < subject; z++ ) { 
	    	 
	    	 total += grade[z];
	    	 
	     }
	     
	     
	     
	     ave = total / subject;
	     
	     System.out.println("Average: " + ave);
				
				if(ave < 75) {
					status = "Failed";
					System.out.println("Status: " + status);
				} else if (ave >= 75 && ave <= 100 ) {
					status = "Passed";
					System.out.println("Status: " + status);
				} else {
					status = "Invalid Input";
					System.out.println("Status: "+ status);
				}
	    	  
	    	  break;
	    	  
	      case "c" , "C" :
	                
	    	  
	    	  System.out.println("Student Name: " + name);
	    	  System.out.println("Student ID: " + snumber);	    	  
	    	  System.out.println("Average Grade: " + ave);
	    	  System.out.println("Status: " + status);
	    	  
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
