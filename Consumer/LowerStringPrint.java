package com.Consumer;

import java.util.function.Consumer;

public class LowerStringPrint {

	public static void main(String[] args) {
		
		Consumer <String> c = s-> System.out.println(s.toLowerCase());
		c.accept("JAVA IS AWESOME");

	}

}
