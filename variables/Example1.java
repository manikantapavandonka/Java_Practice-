package com.variables;

public class Example1 {
      static String Showroom = "Elite Motors";
      String carmodel;
      int carprice;
	public static void main(String[] args) {
		 Example1 obj1 = new Example1();
		 obj1.carmodel = "Tesla Model";
		 obj1.carprice = 80000;
		 Example1 obj2 = new Example1();
		 obj2.carmodel = "Elite Motors";
		 obj2.carprice = 75000;
		 
		 System.out.println("Showroom Name :"+Showroom);
		 System.out.println("Car Model :"+obj1.carmodel);
		 System.out.println("Showroom Name :"+obj1.carprice);
		 System.out.println("--------------------------------");
		 System.out.println("Showroom Name :"+Showroom);
		 System.out.println("Showroom Name :"+obj2.carmodel);
		 System.out.println("Showroom Name :"+obj2.carprice);
		 
	}

}
