package com.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class LargestElement {

	public static void main(String[] args) {
		
		ArrayList <Integer> num = new ArrayList<>();
		
		num.add(12);
		num.add(5);
		num.add(23);
		num.add(34);
		num.add(56);
		
		System.out.println(num);
		
		System.out.println(Collections.max(num));
		

	}

}
