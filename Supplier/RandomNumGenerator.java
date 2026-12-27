package com.Supplier;

import java.util.Random;
import java.util.function.Supplier;

public class RandomNumGenerator {

	public static void main(String[] args) {
		Random r = new Random();
		Supplier <Integer> s = ()-> r.nextInt(200);
		System.out.println(s.get());
	}

}
