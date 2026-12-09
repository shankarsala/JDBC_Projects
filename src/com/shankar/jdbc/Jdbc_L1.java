package com.shankar.jdbc;
// Import packages 
import java.sql.*;

public class Jdbc_L1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
      //Load and register the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Establish the connection -- by invoke .getConnection
		String url = "jdbc:mysql://localhost:3306/test_jdbc";
		String user = "root";
		String password = "J3@RmTbg&p";
		 Connection connect = DriverManager.getConnection(url, user, password);
		 
//		 Create a Statement Object
		 Statement statement = connect.createStatement();
		 
//		 Execute the Query
		 
//		 Process the Result
//		 Close the Resources
		

	}

}
