package com.Consumer;

import java.util.function.Consumer;

public class EvenOrOddCheck {

	public static void main(String[] args) {
		
		Consumer <Integer> c = i->{
			
		if(i%2==0) {
				System.out.println("Even Number");
		}else {
			System.out.println("Odd Number");
		} };
		c.accept(4);

	}

}
