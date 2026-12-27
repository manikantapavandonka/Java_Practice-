package com.Predicate;

import java.util.function.Predicate;

public class LengthCheck {

	public static void main(String[] args) {
 
		 Predicate <String> p = n -> n.length() > 5; 
		 System.out.println(p.test("java"));
		 System.out.println(p.test("Hello World"));
		 System.out.println(p.test("Awesome"));
		
	}

}
