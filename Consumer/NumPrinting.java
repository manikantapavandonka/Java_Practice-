package com.Consumer;

import java.util.function.Consumer;

public class NumPrinting {

	public static void main(String[] args) {
		
		Consumer <Integer> c = i -> System.out.println(i);
		c.accept(123);

	}

}
