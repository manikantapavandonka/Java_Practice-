package com.Function;

import java.util.function.Function;

public class IntToString {

	public static void main(String[] args) {
		
		Function <Integer, String> s = n-> n.toString();
		System.out.println(s.apply(1+23));

	}

}
