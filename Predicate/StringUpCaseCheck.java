package com.Predicate;

import java.util.function.Predicate;

public class StringUpCaseCheck {

	public static void main(String[] args) {
		
		Predicate <String> p = n ->n.equals(n.toUpperCase());
                 System.out.println(p.test("JAVA"));
                 System.out.println(p.test("Java"));
                 System.out.println(p.test("PYTHON"));
	}

}
