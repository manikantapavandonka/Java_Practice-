package com.Function;

import java.util.function.Function;

public class IncrementNumber {

	public static void main(String[] args) {
		
		Function <Integer, Integer> f = n->n+=10;
		System.out.println(f.apply(35));

	}

}
