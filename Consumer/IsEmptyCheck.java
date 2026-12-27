package com.Consumer;

import java.util.function.Consumer;

public class IsEmptyCheck {

	public static void main(String[] args) {
		
		Consumer <String> c = i-> System.out.println(i.isEmpty());
		c.accept("");

	}

}
