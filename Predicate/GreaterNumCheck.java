package com.Predicate;

import java.util.function.Predicate;

public class GreaterNumCheck {

	public static void main(String[] args) {
 
		Predicate <Integer> p = n -> n > 100;
		System.out.println(p.test(101));
		System.out.println(p.test(66));
		System.out.println(p.test(23));
	}

}
