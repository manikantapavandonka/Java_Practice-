package com.Lambda;
interface Numbers{
	int max(int a, int b);
}
public class MaxNumOfTwoNum {

	public static void main(String[] args) {
          Numbers n = (a , b)-> a>b ? a : b;
          System.out.println(n.max(35, 30));
	}

}
