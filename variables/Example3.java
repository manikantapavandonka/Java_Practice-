package com.variables;

public class Example3 {
       static String college;
       String address;
       int pincode;
	public static void main(String[] args) {
		college = "Narayana College";
		Example3 obj1 = new Example3();
		obj1.address = "KPHB";
		obj1.pincode = 500123;
		Example3 obj2 = new Example3();
		obj2.address = "erragadda";
		obj2.pincode = 500124;
		college = "Aditya college";
		 System.out.println("Name Of The College :" +college);
		 System.out.println("Address :" +obj1.address);
		 System.out.println("Pincode :" +obj1.pincode);
		 System.out.println("------------------------------------");
		 System.out.println("Name Of The College:" +college);
		 System.out.println("Address :" +obj2.address);
		 System.out.println("Pincode :" +obj2.pincode);
		 
	}

}
