package com.Supplier;

import java.util.function.Supplier;


public class YearReturn {

	public static void main(String[] args) {
       
		Supplier<Integer>s = ()-> java.time.Year.now().getValue();
		System.out.println(s.get());
		
	}

}
