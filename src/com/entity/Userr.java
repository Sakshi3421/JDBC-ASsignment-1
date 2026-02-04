package com.entity;

public class Userr {
	private String username;
	private String email;
	private String password;
	private String gender;
	private String mobileno;
	private String addres;
	
	
	
	
	public Userr() {
		
	}

	public Userr(String username, String email, String password,String gender, String mobileno, String addres) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.gender = gender;
		this.mobileno = mobileno;
		this.addres = addres;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobileno() {
		return mobileno;
	}
	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}
	public String getAddres() {
		return addres;
	}
	public void setAddres(String addres) {
		this.addres = addres;
	}

}
