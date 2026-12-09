package com.shankar.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Jdbc_L4_RetrievingData {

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
			 String sql = "SELECT * from studentinfo";
		
			 ResultSet rs = statement.executeQuery(sql);
			 
//			 Process the Result
			 while(rs.next()) {
//				int id = rs.getInt(1);
//				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
			    System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getInt("age")+" "+rs.getString("city"));

			 }
			 
//			 Close the Resources
			 rs.close();
			 statement.close();
			 connect.close();
			

		}
}
