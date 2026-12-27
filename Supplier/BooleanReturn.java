package com.Supplier;

import java.util.function.Supplier;

public class BooleanReturn {

	public static void main(String[] args) {
		
		Supplier <Boolean> s = ()-> 10>5;
		System.out.println(s.get());

	}

}
