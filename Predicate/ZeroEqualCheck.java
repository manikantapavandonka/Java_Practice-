package com.Predicate;

import java.util.function.Predicate;

public class ZeroEqualCheck {

	public static void main(String[] args) {
		
		Predicate <Integer> p = n -> n==0;
		System.out.println(p.test(0));
		System.out.println(p.test(10));
		System.out.println(p.test(-5));

	}

}
