package com.Predicate;

import java.util.function.Predicate;

public class PositiveNumCheck {

	public static void main(String[] args) {
		
    Predicate<Integer> p = n -> n>=0;
    
    System.out.println(p.test(-1));
	}

}
