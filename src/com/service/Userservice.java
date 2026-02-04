package com.service;
import java.util.ArrayList;

import com.exceptionn.UserNotFoundException;
import com.daoo.Userdao;
import com.entity.Userr;


public class Userservice {
	
	Userdao dao=new Userdao();
	
	public String SaveUserr(Userr user) {
		String msg=dao.SaveUser(user);
		return msg;

	}
	
	public String UpdateUserr(Userr user) {
		String msg=dao.UpdateUserr(user);
				return msg;
	}
	
	public Userr GetUserbyName(String username)
	{
		Userr user=dao.GetUserbyName(username);
		if(user==null)
		{
			throw new UserNotFoundException("userr not found with username"+username);
		}
		return user;
	}
	public ArrayList<Userr> getAlluserrr() 
	{
		ArrayList<Userr> user=dao.getAllUser();
		
		return user;
	}
	
	 public String deleteUser(String username) {
	        String msg = dao.deleteByUsername(username);
	        if (msg == null) {
	            throw new UserNotFoundException("User not found with username: " + username);
	        }
	        return msg;
	    }
	 
	 public String deleteAllUserss() {
	        return dao.deleteAllUsers();
	    
	 }

}
