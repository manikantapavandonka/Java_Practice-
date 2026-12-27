package com.ThorwAndThrows;

public class AgeValidation {

	public static void main(String[] args) {
		
		int age = 16;
		try {
		if(age<18){
			throw new IllegalArgumentException("Invalid age");
		}
		System.out.println("Eligible");

	}catch(IllegalArgumentException e){
		System.out.println("Age must be 18 or above");
	}
		
	}

}
