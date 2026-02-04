package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.UserController;
import com.entity.Userr;
import com.exceptionn.UserNotFoundException;

public class Usermain {
	
	public static void main(String[] args) {
		
		UserController userrr=new UserController();
		
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			
			System.out.println("1.save user");
			System.out.println("2.update user");
			System.out.println("3.get user by name");
			System.out.println("4.All user");
			System.out.println("5.delete by name");
			System.out.println("6.delete all");
			System.out.println("7.exit");
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			sc.nextLine();
			
			if(choice==1) {
				
				System.out.println("Enter Username");
				String username=sc.nextLine();
				//sc.nextLine();
				
				System.out.println("Enter email");
				String email=sc.nextLine();
				//sc.nextLine();
				
				System.out.println("Enter password");
				String password=sc.nextLine();
				//sc.nextLine();
				
				System.out.println("enter gender");
				String gender=sc.nextLine();
				//sc.nextLine();
				
				System.out.println("enter mobileno");
				String mobileno=sc.nextLine();
				//sc.nextInt();
				
				System.out.println("enetr Address");
				String addres=sc.nextLine();
				//sc.nextLine();
				
				Userr use=new Userr();
				
				use.setUsername(username);
				use.setEmail(email);
				use.setPassword(password);
				use.setGender(gender);
				use.setMobileno(mobileno);
				use.setAddres(addres);
				
				String msg=userrr.Saveuser(use);
				System.out.println(msg);
				
			}
			else if(choice==2) {
				System.out.println("Enter Username to update");
				String username=sc.nextLine();
				
				System.out.println("Enter email");
				String email=sc.nextLine();
				
				System.out.println("Enter password");
				String password=sc.nextLine();
				
				System.out.println("enter gender");
				String gender=sc.nextLine();
				
				System.out.println("enter mobileno");
				String mobileno=sc.nextLine();
								
				System.out.println("enetr Address");
				String addres=sc.nextLine();
				
				Userr use=new Userr();
				
				use.setUsername(username);
				use.setEmail(email);
				use.setPassword(password);
				use.setGender(gender);
				use.setMobileno(mobileno);
				use.setAddres(addres);
				
				String msg=userrr.UpdateUserr(use);
				System.out.println(msg);
				
				
			}
			
			else if(choice==3)
			{
				System.out.println("enter name to get userr...");
				String username=sc.nextLine();
				
				try {
				
				Userr use=userrr.getByusername(username);
				System.out.println(use.getUsername());
				System.out.println(use.getEmail());
				System.out.println(use.getPassword());
				System.out.println(use.getGender());
				System.out.println(use.getMobileno());
				System.out.println(use.getAddres());
				
				String upMsg =userrr.UpdateUserr(use);
	            System.out.println(upMsg);
	    	  }
	    	  catch(UserNotFoundException e) {
	          System.out.println(e.getMessage());
	    	  }
			}
				
				else if(choice==4)
			    {
			    	ArrayList<Userr> use=userrr.getAllEmployees();
			    	for(Userr user:use)
			    	{
			    		  System.out.println(user.getUsername());
				    	  System.out.println(user.getEmail());
				    	  System.out.println(user.getPassword());
				    	  System.out.println(user.getGender());
				    	  System.out.println(user.getMobileno());
				    	  System.out.println(user.getAddres());
				    	  
				    	  System.out.println("--------------------------------------");
				    	  
			    	}
			     }
			
			    	
			    	else if(choice==5)
				    {
				    	System.out.println("Enter Username to delete userr");
				    	String username=sc.nextLine();
				    	try {
				    	
				    String msg=	userrr.delete(username);
				    System.out.println(msg);
				    }catch(UserNotFoundException e)
				    	{
				    	System.out.println(e.getMessage());
				    	}
				    }
			    	else if (choice == 6) {
			    	    String msg = userrr.DeleteAllUsers();
			    	    System.out.println(msg);
			    	}

			 	  }
		
		}
	}
			 	   
			

		
		
	


