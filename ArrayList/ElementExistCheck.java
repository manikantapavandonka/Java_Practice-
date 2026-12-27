package com.ArrayList;

import java.util.ArrayList;

public class ElementExistCheck {

	public static void main(String[] args) {
		
		ArrayList <String> names= new ArrayList<>();
		
		names.add("Krish");
		names.add("Surya");
		names.add("Prasad");
		names.add("Bhuvan");
		names.add("Raju");
		
		System.out.println(names);
		System.out.println(names.contains("Prasad"));

	}

}
