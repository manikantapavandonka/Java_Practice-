package com.StringHandling;

public class PalindromeCheck {
	
	static String name = "mad";

	public static void main(String[] args) {
		
		String Reverse = new StringBuilder(name).reverse().toString();
		
		if(name.equals(Reverse)) {
			System.out.println("Is a Palindrome");
		}else {
			System.out.println("Is not a palindrome");
		}

	}

}
