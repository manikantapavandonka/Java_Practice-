package com.practice;

class Person{
	String name = "ravi";
	int age = 21;
	void displayPerson() {
		System.out.println("Name: "+name + "\nAge :"+age);
	}
}
class Employee extends Person{
	int employeeId = 101;
	double salary = 20000.0;
	void displayEmployee(){
		System.out.println("Employee Id :"+employeeId + "\nSalary :"+salary);
	}
}
class Manager extends Employee{
	int teamsize = 4;
	void manageTeam() {
		System.out.println("Manager manages the team !"); 
	}
}
public class Task2 {
	
	public static void main(String[] args) {
           Manager obj = new Manager();
           obj.displayPerson();
           obj.displayEmployee();
           obj.manageTeam();
	}

}
