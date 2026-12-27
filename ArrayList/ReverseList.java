package com.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseList {

	public static void main(String[] args) {
     
		ArrayList <Integer> num = new ArrayList <>();
		
		num.add(1);
		num.add(2);
		num.add(3);
		num.add(4);
		num.add(5);
		
		System.out.println(num.reversed());
//		it provides reversed copy but cannot change original list
		
//		or
		
		Collections.reverse(num);
        System.out.println(num);		 
		
	}

}
