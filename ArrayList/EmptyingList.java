package com.ArrayList;

import java.util.ArrayList;

public class EmptyingList {

	public static void main(String[] args) {

        ArrayList <String> names= new ArrayList<>();
		
		names.add("Krish");
		names.add("Surya");
		names.add("Prasad");
		names.add("Bhuvan");
		names.add("Raju");
		
		names.clear();
		System.out.println(names.isEmpty());
		
	}

}
