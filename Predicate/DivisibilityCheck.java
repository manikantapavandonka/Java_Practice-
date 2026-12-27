package com.Predicate;

import java.util.function.Predicate;

public class DivisibilityCheck {

	public static void main(String[] args) {
		
		Predicate <Integer> p = n -> n%3==0 && n%5==0;
		System.out.println(p.test(100));
		System.out.println(p.test(0));
		System.out.println(p.test(45));

	}

}
