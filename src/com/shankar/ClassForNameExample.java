package com.shankar;

import java.sql.DriverManager;

public class ClassForNameExample {

	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("com.shankar.Demo");
//		Demo d = new Demo();
		

	}

	
}

class Demo{
	static {
		System.out.println("Static Block");
	}
	
	{
		System.out.println("Instance block ==> non static");
	}
}