package com.Supplier;

import java.util.function.Supplier;

public class CharReturn {

	public static void main(String[] args) {
		
		Supplier<Character>s = ()-> 'A';
		System.out.println(s.get());

	}

}
