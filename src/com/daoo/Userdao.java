package com.daoo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.entity.Userr;
import com.jdbc.jdbccon;

public class Userdao {
	
	Connection us=jdbccon.jdbcconnection();
	
	public String SaveUser(Userr userr) 
	{
		
		try {
			PreparedStatement ust=us.prepareStatement("insert into users values(?,?,?,?,?,?)");
			
			ust.setString(1,userr.getUsername());
			ust.setString(2,userr.getEmail());
			ust.setString(3,userr.getPassword());
			ust.setString(4, userr.getGender());
			ust.setString(5,userr.getMobileno());
			ust.setString(6,userr.getAddres());
			
			ust.executeUpdate();
		} catch (SQLException e) {
			
						e.printStackTrace();
		}
		return"user store successfully";
	
	}
	
	public String UpdateUserr(Userr user) 
	{
		
		try {
			PreparedStatement pst=us.prepareStatement("update users set email=?,password=?,gender=?,mobileno=?,addres=? where username=?");
			
			pst.setString(1, user.getEmail());
			pst.setString(2,user.getPassword());
			pst.setString(3, user.getGender());
			pst.setString(4,user.getMobileno());
			pst.setString(5,user.getAddres());
			pst.setString(6,user.getUsername());
			
			int count=pst.executeUpdate();
			
			if (count > 0) {
	            return "User updated successfully";
	        } else {
	            return "User not found";
	        }

			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return"user update succefully";
		
		
	}
	
	public Userr GetUserbyName(String username)
	{
		Userr user=null;
		try {
			PreparedStatement pst=us.prepareStatement("Select *from users Where username=?");
			pst.setString(1, username);
			
            ResultSet rs=pst.executeQuery();
			
			while(rs.next())
			{
				
				String username1=rs.getString("username");
				String email=rs.getString("email");
				String password=rs.getString("password");
				String gender=rs.getString("gender");
				String mobileno=rs.getString("mobileno");
				String addres=rs.getString("addres");
				
				user=new Userr(username1 ,email,password,gender,mobileno,addres); 
				
			}
			
			
		} catch(SQLException e) {
				e.printStackTrace();
		}
		return user;
	}
	
	
	public ArrayList<Userr> getAllUser()
	{
		
		ArrayList<Userr> users=new ArrayList<Userr>();
		try {
			PreparedStatement pst=us.prepareStatement("Select* From users");
			
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				
				String username1=rs.getString("username");
				String email=rs.getString("email");
				String password=rs.getString("password");
				String gender=rs.getString("gender");
				String mobileno=rs.getString("mobileno");
				String addres=rs.getString("addres");
				
				Userr Userrr=new Userr(username1 ,email,password,gender,mobileno,addres);
				users.add(Userrr);
				
				
				
			}
			
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return users;
	}
	
	public String deleteByUsername(String username)
	{
	  try {
			
		PreparedStatement pst=us.prepareStatement("delete From users where username=?");
		   
		pst.setString(1, username);
		int value=pst.executeUpdate();
	    if(value>0)
	    {
	    	return"Userr deleted succesfully";
	    }
	    else
	    {
	    	  return null;
	    }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return  null;
}
	
	 public String deleteAllUsers() {
		 
	        try {
	            PreparedStatement pst =
	                us.prepareStatement("TRUNCATE TABLE users");
	            pst.executeUpdate();
	            return "All users deleted successfully";
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        
	        return null;
	 }
	     

	}
	



	
