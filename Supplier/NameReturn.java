package com.Supplier;

import java.util.function.Supplier;

public class NameReturn {

	public static void main(String[] args) {
     
		Supplier <String> s = ()-> "RAVI";
		System.out.println(s.get());
		
	}

}
