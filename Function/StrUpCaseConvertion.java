package com.Function;

import java.util.function.Function;

public class StrUpCaseConvertion {

	public static void main(String[] args) {
		
		Function <String, String> f = s-> s.toUpperCase();
		System.out.println(f.apply("java"));

	}

}
