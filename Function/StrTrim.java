package com.Function;

import java.util.function.Function;

public class StrTrim {

	public static void main(String[] args) {

		Function <String, String> f = s-> s.trim();
		System.out.println(f.apply("  Java is awesome   "));
		
	}

}
