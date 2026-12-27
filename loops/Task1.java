package com.loops;
import java.util.Scanner;
public class Task1 {
	static int number;
	 static int sum;
 static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
//        for(int i=1; i<=10; i++) {
//        	System.out.println(i);
//        }
//        for(int i=10; i>=1; i--) {
//        	System.out.println(i);
//        }
//		for(int i=1; i<=20; i++) {
//			System.out.println(i);
//		}
//		System.out.println("Even Numbers:");
//		for(int i=2; i<=20; i+=2) {
//			System.out.println(i);
//		}
//		System.out.println("Odd Numbers:");
//		for(int i=1; i<=20; i+=2) {
//			System.out.println(i);
//		}
//		System.out.println("Table");
//		System.out.println("Enter Number:"+ number);
//		int number = sc.nextInt();
//		for(int i=1; i<=20; i++) {
//			System.out.println(number + "x" + i + "="+(number*i));
//		}
//sum of 10 numbers
//		for(int i=1; i<=10;i++) {
//			sum = sum+i;
//----------------------count finding-----------------
//		System.out.println("sum: "+sum);
//	    int count = 0;
//		for(int i=2; i<=100; i+=2) {
//			count++;
//		System.out.println("count: "+count);
//----------------factorial finding-------------------
//	for(int i=1; i<=20; i++) {
//		System.out.println("Squares: "+(i*i));
//	}
//	
//		
//------------------number power finding--------------
//		int base = 2;
//		int power = 3;
//		int result = 1;
//		for(int i=1; i<=power; i++) {
//			result = result*base;
//		}
//		System.out.println(result);
		
//---------------divisor finding---------------------
		int num = 12;
		int count=0;
		for(int i=1; i<=num; i++) {
			if(num % i == 0) {
				 System.out.println(i);
			}
			count++;
			System.out.println(count);
		}
}

}
