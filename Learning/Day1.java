package com.Learning;

public class Day1 {
	
//	types of variables
//	1.static variable
//	2.non-static or instance variable
//	3.local variable
//	4.parameter variable
	
//	declaration
//	static String name;
	
	int age;
	
//	initialization
	static String name = "Lucky";
	
	
//	static void display() {
//		char gender = 'M';
//		gender = 'f';
//		System.out.println(gender);
//	}
	
	
	static void display(char gender) {
		long phoneNumber = 123456789L;
		System.out.println("Gender: "+gender +"\nPhoneNumber: "+phoneNumber);
	}
	
	public static void main(String[] args) {
		
		Day1 obj = new Day1();
		
		name = "krishna";
		
		 
		
		obj.age = 25;
		
		System.out.println("Student Details:");
		
		System.out.println("Name: "+name + "\nAge: "+obj.age);
		
		display('m');
		 
	}

}
