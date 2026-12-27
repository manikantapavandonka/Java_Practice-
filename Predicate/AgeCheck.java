package com.Predicate;

import java.util.function.Predicate;

public class AgeCheck {

	public static void main(String[] args) {

		Predicate <Integer> p = n -> n >= 18;
		System.out.println(p.test(16));
		System.out.println(p.test(20));
		System.out.println(p.test(33));
	}

}
