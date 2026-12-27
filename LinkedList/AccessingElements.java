package com.LinkedList;

import java.util.Arrays;
import java.util.LinkedList;

public class AccessingElements {

	public static void main(String[] args) {

		LinkedList <Integer> num = new LinkedList<>(Arrays.asList(10,20,30,40,50));
	      
	    System.out.println(num.getFirst());
	    
	    System.out.println(num.getLast());
	   
	    System.out.println(num);
		
	}

}
