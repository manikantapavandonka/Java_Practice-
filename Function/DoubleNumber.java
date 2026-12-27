package com.Function;

import java.util.function.Function;

public class DoubleNumber {

	public static void main(String[] args) {
		
		Function <Integer, Integer> f = n -> n+n;
		System.out.println(f.apply(20));

	}

}
