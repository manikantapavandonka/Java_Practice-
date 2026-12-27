package com.Consumer;

import java.util.function.Consumer;

public class PalindromeCheck {

	public static void main(String[] args) {
		
		Consumer <String> c= s->{ 
			
			 String reversed = new StringBuilder(s).reverse().toString();
			 if(s.equals(reversed)) {
				 System.out.println("is a palindrome");
			 }else {
				 System.out.println("is not a palindrome");
			 }
		};
		c.accept("madam");
		}

	}

