package com.oops;
 class Employee{
	 String name;
	 int id;
	 double salary;
	 
 }
public class Task2 {
	public static void main(String []args) {
		Employee em1= new Employee();
		em1.name ="ravi";
		em1.id=101;
		em1.salary=50000.00;
		System.out.println("Name :"+em1.name + "\nId :"+em1.id + "\nSalary :"+em1.salary);
		System.out.println("---------------------------");
		Employee em2= new Employee();
		em2.name ="srinadh";
		em2.id=102;
		em2.salary=20000.00;
		System.out.println("Name :"+em2.name + "\nId :"+em2.id + "\nSalary :"+em2.salary);
		System.out.println("---------------------------");
		Employee em3= new Employee();
		em3.name ="karthik";
		em3.id=103;
		em3.salary=30000.00;
		System.out.println("Name :"+em3.name + "\nId :"+em3.id + "\nSalary :"+em3.salary);
		System.out.println("---------------------------");
	}
}
