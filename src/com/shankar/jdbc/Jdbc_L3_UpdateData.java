package com.shankar.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Jdbc_L3_UpdateData {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	      //Load and register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Establish the connection -- by invoke .getConnection
			String url = "jdbc:mysql://localhost:3306/test_jdbc";
			String user = "root";
			String password = "J3@RmTbg&p";
			 Connection connect = DriverManager.getConnection(url, user, password);
			 
//			 Create a Statement Object
			 Statement statement = connect.createStatement();
			 
//			 Execute the Query
			 String sql = "UPDATE studentinfo set name='Ram Sharma' where id=2";
		
			 int rowAffected = statement.executeUpdate(sql);
			 
//			 Process the Result
			 if(rowAffected == 0) {
				 System.out.println("Unable to update the data");
			 }else {
				 System.out.println("Data Updated Successfully");
			 }
//			 Close the Resources
			 
			 statement.close();
			 connect.close();
			

		}

}
