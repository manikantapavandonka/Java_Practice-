package com.Supplier;

import java.util.function.Supplier;

public class MultiplyyReturn {

	public static void main(String[] args) {
		
		Supplier <Integer> s = ()-> {
		    return 10*5;	
		};
System.out.println(s.get());
	}

}
