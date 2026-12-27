package com.practice;

class Staff{
   double salary = 50000.0;
}
class Teamlead extends Staff{
	double salary = 20000.0;
	
	void displaySalary() {
		System.out.println("Manager salary :"+salary);
		System.out.println("Employee salary :"+super.salary);
	}
}
public class Task4 {
        public static void main(String[]args) {
        	Teamlead obj = new Teamlead();
        	obj.displaySalary();
        }
}
