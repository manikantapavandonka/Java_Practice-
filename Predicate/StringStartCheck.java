package com.Predicate;

import java.util.function.Predicate;

public class StringStartCheck {

	public static void main(String[] args) {
 
		Predicate <String> p = n -> n.startsWith("java");
		
		System.out.println(p.test("Java"));
		
		System.out.println(p.test("java programming"));
		
		System.out.println(p.test("Python"));
		
		System.out.println(p.test("java is awesome"));
		
	}

}
