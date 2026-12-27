package com.Lambda;
interface Runnable{
	void print();
}
public class Hello {

	public static void main(String[] args) {
            Runnable r = ()->System.out.println("Hello World");
            r.print();
	}

}

//it work because we have run method in the predefined Runnable
//public class Hello {
//	
//	public static void main(String[] args) {
//		Runnable r = ()->System.out.println("Hello World");
//		r.run();
//	}
//	
//}
//in this we are just using the predefined interface 
//public class Hello {
//    public static void main(String[] args) {
//
//        java.lang.Runnable r =
//                () -> System.out.println("Hello Java");
//
//        r.run();
//    }
//}


