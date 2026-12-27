package com.Predicate;

import java.util.function.Predicate;

public class LimNumCheck {

	public static void main(String[] args) {

		Predicate <Integer> p = n -> n>=1 && n<=50;
		System.out.println(p.test(125));
		System.out.println(p.test(25));
		System.out.println(p.test(50));
		
	}

}
