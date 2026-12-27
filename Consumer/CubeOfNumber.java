package com.Consumer;

import java.util.function.Consumer;

public class CubeOfNumber {

	public static void main(String[] args) {

		Consumer <Integer> c = i->System.out.println(i*i*i);
		c.accept(45);
				
		
	}

}
