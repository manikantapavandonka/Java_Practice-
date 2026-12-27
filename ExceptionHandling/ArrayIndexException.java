package com.ExceptionHandling;

public class ArrayIndexException {

	public static void main(String[] args) {
 
		int[] nums = {10, 20, 30, 40, 50};
		
		try {
		System.out.println(nums[10]);	 
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Invalid array index");
			System.out.println(e.getMessage());
		}
		
	}

}
