package com.ArrayList;

import java.util.ArrayList;

public class SumOfElements {

	public static void main(String[] args) {
		
        ArrayList <Integer> num = new ArrayList <>();
		int sum=0;
		num.add(1);
		num.add(2);
		num.add(3);
		num.add(4);
		num.add(5);
		
		for(int i=0; i<num.size(); i++) {
			sum = sum + num.get(i);
		}
		System.out.println(sum);

	}

}
