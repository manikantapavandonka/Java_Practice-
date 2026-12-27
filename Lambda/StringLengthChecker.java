package com.Lambda;
interface Length{
	int checker(String str);
}
public class StringLengthChecker {

	public static void main(String[] args) {
            Length l = (str) ->str.length();
            System.out.println("Length: "+l.checker("Hello Java"));
	}

}
