package com.methods;

public class Example1 {
        public static void cal(int result) {
        	int a = 20;
        	int b = 34;
        	result= a+b;
        	System.out.println(result);
//        	this approach is not recommended
        }
	public static void main(String[] args) {
		 Example1.cal(0);
	}

}
