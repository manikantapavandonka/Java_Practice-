package com.practice;
  class Student{
	  void display() {
		  System.out.println("Student Details");
	  }
  }
  class Teacher extends Student{
	  void display() {
		  System.out.println("Teacher Details");
	  }
	  void displayBoth() {
		  display();
		  super.display();
	  }
  }
public class Task5 {

	public static void main(String[] args) {
       Teacher obj = new Teacher();
       obj.displayBoth();
	}

}
