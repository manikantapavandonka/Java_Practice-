package com.Predicate;

import java.util.function.Predicate;

public class EmptyStringCheck {

	public static void main(String[] args) {

		Predicate <String> p = n -> n.isEmpty();
		System.out.println(p.test(""));
		System.out.println(p.test("Hello"));
		System.out.println(p.test("0"));
		
	}

}
