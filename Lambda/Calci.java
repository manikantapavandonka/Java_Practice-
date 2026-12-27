package com.Lambda;
interface Calculator{
	int cal(int a ,int b);
}
public class Calci {

	public static void main(String[] args) {
            Calculator c = (a , b)-> (a+b);
            System.out.println("Addition: "+c.cal(20,5));
            Calculator c1 = (a , b)-> (a-b);
            System.out.println("Subtraction: "+c1.cal(20,5));
            Calculator c2 = (a , b)-> (a*b);
            System.out.println("Multiplication: "+c2.cal(20,5));
            Calculator c3 = (a , b)-> (a/b);
            System.out.println("Division: "+c3.cal(20,5));
	}

}
