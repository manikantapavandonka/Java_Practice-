package com.ArrayList;

import java.util.ArrayList;

public class ReplaceNewElement {

	public static void main(String[] args) {

		ArrayList<String>names = new ArrayList<>();
		
		names.add("Vinay");
		names.add("Srikanth");
		names.add("Aniketh");
		names.add("Rajesh");
		names.add("Suresh");
		
		names.set(2,"ankith");
		System.out.println(names);
		
		
		
	}

}
