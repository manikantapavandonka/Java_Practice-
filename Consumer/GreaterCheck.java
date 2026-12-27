package com.Consumer;

import java.util.function.Consumer;

public class GreaterCheck {

	public static void main(String[] args) {
		
		Consumer <Integer> c = i-> System.out.println(i>100);
		c.accept(50);
		c.accept(101);

	}

}
