package com.ExceptionHandling;

public class DivisionException {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 0;
		
		try {
			int sum = a/b;
			System.out.println(sum);
			
		}catch(ArithmeticException e){
			System.out.println("Cannot divide by zero");
		}
		
		System.out.println("program continues");
	}

}
