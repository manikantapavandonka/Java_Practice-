package com.Predicate;

import java.util.function.Predicate;

public class NegNumCheck {

	public static void main(String[] args) {
		
		Predicate<Integer> p = n -> n < 0;
		
		System.out.println(p.test(-2));
		System.out.println(p.test(-1));
		System.out.println(p.test(0));
		System.out.println(p.test(5));
		System.out.println(p.test(100));

	}

}
