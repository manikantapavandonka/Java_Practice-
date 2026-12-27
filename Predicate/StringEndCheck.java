package com.Predicate;

import java.util.function.Predicate;

public class StringEndCheck {

	public static void main(String[] args) {
		
		Predicate <String> p = n -> n.endsWith("java");
		System.out.println(p.test("i love java"));
		System.out.println(p.test("this is java"));
		System.out.println(p.test("java is awesome"));

	}

}
