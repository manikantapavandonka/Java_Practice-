package com.practice;

        class Grand{
        	String name = "raju";
        	Grand(){
        		System.out.println("Person constructor");
        	}
           void grand(){
        		System.out.println("Grand name :"+name);
        	}
        }
        class Parent1 extends Grand{
        	String name = "naveen";
        	int id = 101;
        	Parent1(){
                super();
        		System.out.println("Employee constructor");
        	}
        	void parent() {
        		System.out.println("parent name :"+name);
        		System.out.println("parent id :"+id);
        	}
        }
        class Child1 extends Parent1{
        	String name = "praveen";
        	int id = 22;
        	double salary = 50000.0;
        	Child1(){
        		super();
        		System.out.println("Manager constructor");
        	}
        	void display() {
        		grand();
        		parent();
        		System.out.println("child name :"+name);
        		System.out.println("child id :"+id);
        		System.out.println("child salary :"+salary);
        	}
        }
  public class Task6 {
	public static void main(String[] args) {
		Child1 obj = new Child1();
		obj.display();
         
	}

}
