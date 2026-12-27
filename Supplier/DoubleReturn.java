package com.Supplier;

import java.util.function.Supplier;

public class DoubleReturn {

	public static void main(String[] args) {
   
		Supplier <Double> s = ()-> 99.99;
		System.out.println(s.get());
		
	}

}
