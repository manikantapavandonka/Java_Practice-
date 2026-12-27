package com.Function;

import java.util.function.Function;

public class StrLowCaseConvertion {

	public static void main(String[] args) {
		
		Function <String, String> f = s-> s.toLowerCase();
		System.out.println(f.apply("JAVA"));

	}

}
