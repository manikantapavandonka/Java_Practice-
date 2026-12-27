package com.Function;

import java.util.function.Function;

public class StrToInt {

	public static void main(String[] args) {
		
		Function <String, Integer> f = s->Integer.parseInt(s);
		System.out.println(f.apply("1234"));
		System.out.println(f.apply("100"));
		System.out.println(f.apply("1212"));

	}

}
