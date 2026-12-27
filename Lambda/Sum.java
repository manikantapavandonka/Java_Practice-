package com.Lambda;
interface Number{
	int cal(int a, int b);
}
public class Sum {

	public static void main(String[] args) {
        Number n = (a,b)-> 
        { int total = a+b;
        System.out.println("Sum: "+total);
        return total;
        };
        int result = n.cal(2, 4);
        System.out.println("Returned value: "+result);
        
	}

}
