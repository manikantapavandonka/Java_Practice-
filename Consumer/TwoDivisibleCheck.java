package com.Consumer;

import java.util.function.Consumer;

public class TwoDivisibleCheck {

	public static void main(String[] args) {
		
		Consumer <Integer> c = i-> System.out.println(i%3==0 && i%5==0);
		c.accept(23);

	}

}
