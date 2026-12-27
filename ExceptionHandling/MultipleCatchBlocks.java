package com.ExceptionHandling;

public class MultipleCatchBlocks {
	
	public static void main(String[] args) {
		int[] nums = {10, 20, 30};
		int a = 10;
		int b = 0;
		
		try {
			int sum = a/b;
			System.out.println(sum);
			System.out.println(nums[10]);
			
		}catch(ArithmeticException e){
			System.out.println("Cannot be divided by zero");
		}catch(ArrayIndexOutOfBoundsException s){
			System.out.println("Enter valid index");
		}
		

	}
}

