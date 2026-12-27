package com.ExceptionHandling;

public class NumberFormat {
	
	static String name = "abc";

	public static void main(String[] args) {
		
		try {
			Integer.parseInt(name);
			System.out.println(name);
		}catch(NumberFormatException e) {
			System.out.println("Invalid value");
		}finally {
			System.out.println("conversion attempt completed");
		}
		

	}

}
