package com.Lambda;
interface CalSqaure{
	int cal(int n);
	 
}
public class Square {

	public static void main(String[] args) {
      CalSqaure c = (n)-> n*n;
      int result= c.cal(5);
      System.out.println(result);
	}

}
