package com.ArrayList;
import java.util.ArrayList;

public class ArrayListCreation {

	public static void main(String[] args) {
    
		ArrayList <String> names = new ArrayList<>();
		
		names.add("Ravi");
		names.add("Nagendra");
		names.add("Shiva");
		names.add("Praveen");
		names.add("ankith");
		
		for(int i=0; i<names.size(); i++) {
			System.out.println(names.get(i));
		}
		
		 
	}

}
