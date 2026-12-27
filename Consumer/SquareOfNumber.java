package com.Consumer;

import java.util.function.Consumer;

public class SquareOfNumber {

	public static void main(String[] args) {

		Consumer <Integer> c = i -> System.out.println(i*i);
		c.accept(5);
		
	}

}
