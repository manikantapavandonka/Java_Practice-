package com.ThowAndThrows;

public class AgeVerification {
	
	static void validateAge(int age) {
		if(age<0){
			throw new IllegalArgumentException("The value should not be negative");
		}else if(age<18){
			throw new IllegalArgumentException("Invalid Age");
		}else {
			System.out.println("Eligible for registration");
		}
	}

	public static void main(String[] args) {
		
		try {
			validateAge(19);
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

}
