package com.ArrayList;

import java.util.ArrayList;

public class RemoveElement {

	public static void main(String[] args) {
		
		ArrayList <String> names = new ArrayList<>();
		
		names.add("Anand");
		names.add("Praveen");
		names.add("Raju");
		names.add("Kiran");
		names.add("Suraj");
		
		names.remove(2);

		System.out.println(names);
	}

}
