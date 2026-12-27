package com.ExceptionHandling;

public class NumberException {

	public static void main(String[] args) {
		
		String value = "abc";

		try {
			Integer.parseInt(value);
		}catch(NumberFormatException e) {
			System.out.println("Please enter a valid number");
		}
	}

}
