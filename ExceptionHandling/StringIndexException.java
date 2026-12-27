package com.ExceptionHandling;

public class StringIndexException {

	public static void main(String[] args) {

		String name = "Java";
		
		try {
			System.out.println(name.charAt(10));
		}catch(StringIndexOutOfBoundsException e){
			System.out.println("Invalid string position");
			System.out.println(e.getMessage());
		}
		
	}

}
