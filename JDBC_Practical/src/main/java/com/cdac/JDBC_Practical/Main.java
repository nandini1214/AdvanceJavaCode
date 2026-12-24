package com.cdac.JDBC_Practical;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
public static void main(String[] args) {
	String url = "jdbc:mysql://localhost:3306/hiber";
	String username = "root";
	String password = "Nandini@4121";
	
	try {
		Connection con = DriverManager.getConnection(url,username,password);
		System.out.println("Connection Successfull");
	}catch(SQLException se) {
		
	}
}
}
