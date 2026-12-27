package com.ExceptionHandling;

public class NestedTryCatch {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;
		try {
			System.out.println("Outer try block");
			try {
				int sum = a/b;
			}catch(ArithmeticException e) {
				System.out.println("Cannot be divided by zero");
			}
		}catch(Exception e){
			System.out.println("continue");
		}

	}

}
