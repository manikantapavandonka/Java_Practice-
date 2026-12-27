package com.Predicate;

import java.util.function.Predicate;

public class OddNumCheck {

	public static void main(String[] args) {

		Predicate <Integer> p = n-> n%2!=0;
		System.out.println(p.test(23));
		System.out.println(p.test(76));
		System.out.println(p.test(20));
		 
	}

}
