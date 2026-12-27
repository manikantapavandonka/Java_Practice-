package com.Lambda;
interface Accept{
	 boolean numberChecker(int n);
}
public class EvenOrOdd {

	public static void main(String[] args) {
         Accept a = (n)-> n%2==0;
         System.out.println(a.numberChecker(5));
	}

}
