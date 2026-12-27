package com.LinkedList;

import java.util.Arrays;
import java.util.LinkedList;

public class FIrstAndLastElementAdding {

	public static void main(String[] args) {
		
		LinkedList <Integer> num = new LinkedList<>(Arrays.asList(10,20,30,40,50));
      
		num.addFirst(11);
		num.addLast(51);
		System.out.println(num);
	}

}
