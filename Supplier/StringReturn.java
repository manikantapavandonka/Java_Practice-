package com.Supplier;

import java.util.function.Supplier;

public class StringReturn {

	public static void main(String[] args) {
		
		Supplier <String> s = ()-> "Hello JAVA";
		System.out.println(s.get());

	}

}
