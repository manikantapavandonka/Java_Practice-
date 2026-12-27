package com.Function;

import java.util.function.Function;

public class SpaceReplace {

	public static void main(String[] args) {
		
		Function <String, String> f = s -> s.replace(" ", "_");
		System.out.println(f.apply("Java is awesome"));

	}

}
