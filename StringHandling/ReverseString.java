package com.StringHandling;

public class ReverseString {
	
	static String name = "Java";

	public static void main(String[] args) {
		
		String Reverse = new StringBuilder(name).reverse().toString();
		System.out.println(Reverse);

	}

}
