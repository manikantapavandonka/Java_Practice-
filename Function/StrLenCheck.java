package com.Function;

import java.util.function.Function;

public class StrLenCheck {

	public static void main(String[] args) {
      
		Function <String, Integer> f = n -> n.length();
		System.out.println(f.apply("java"));
	}

}
