package com.Predicate;

import java.util.function.Predicate;

public class ContainCharCheck {

	public static void main(String[] args) {
		
		Predicate <String> p = n -> n.contains("a");
		System.out.println(p.test("Java"));
		System.out.println(p.test("Python"));
		System.out.println(p.test("Cat"));
 
	}

}
