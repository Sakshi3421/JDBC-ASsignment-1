package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class jdbccon {

	private static final String url="jdbc:mysql://localhost:3306/UserManagmentt";
	private static final String username="root";
	private static final String password="root";
	
	public static Connection jdbcconnection() {
		Connection us=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			us=DriverManager.getConnection(url,username,password);
			
		
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		return us;
	}
}
