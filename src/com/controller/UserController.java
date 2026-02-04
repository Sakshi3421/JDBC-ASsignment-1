package com.controller;

import java.util.ArrayList;

import com.entity.Userr;
import com.service.Userservice;

public class UserController {
	
	Userservice service=new Userservice();
	
	public String Saveuser(Userr user) {
		
		String msg=service .SaveUserr(user);
		
		return msg;
	}
	
	public String UpdateUserr(Userr user) {
		String msg=service.UpdateUserr(user);
		return msg;
	}
	
public Userr getByusername(String username) {
		
	    Userr user=service.GetUserbyName(username);
		return user;
	}
	
	public ArrayList<Userr> getAllEmployees() 
	{
		ArrayList<Userr> user=service.getAlluserrr();
		
		return user;
	}
	
	public String delete(String username)
	{
	    return service.deleteUser(username);
	}
	
	
	
	public String DeleteAllUsers() {
		return service.deleteAllUserss();
    }
	
	

}
