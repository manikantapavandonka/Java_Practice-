package com.interfaces;
interface MathUtility{
	static int square(int n) {
		return n*n;
	}
}
public class Task10 {

	public static void main(String[] args) {
      System.out.println("Square: "+MathUtility.square(12));
	}

}
