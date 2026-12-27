package com.variables;

public class Example2 {
	static String library = "City Public Library";
	String Title;
	String Author;
	public static void main(String[]args) {
		Example2 obj1 = new Example2();
		obj1.Author = "The Great Gatsby";
		obj1.Title = "F.Scott Fitzgerald";
	    Example2 obj2 = new Example2();
	    obj2.Author = "1984";
	    obj2.Title = "George Orwell";
	    System.out.println("Library Name :" +library);
	    System.out.println("Book Title :" +obj1.Author);
	    System.out.println("Book Author :" +obj1.Title);
	    System.out.println("----------------------------");
	    System.out.println("Library Name :" +library);
	    System.out.println("Book Title :" +obj2.Author);
	    System.out.println("Book Author :" +obj2.Title);
	    
	}

}
