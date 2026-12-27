package com.Consumer;

import java.util.function.Consumer;

public class UpStringPrint {

	public static void main(String[] args) {

		Consumer <String> c = s-> System.out.println(s.toUpperCase());
		c.accept("java");
		
	}

}
