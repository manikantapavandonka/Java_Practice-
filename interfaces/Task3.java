package com.interfaces;
interface Student{
	void displayDetails();
}
class EngineeringStudent implements Student{
	String name;
	int id;
	String course;
	EngineeringStudent(String name,int id, String course){
		this.name = name;
		this.id = id;
		this.course = course;
	}
	@Override
	public void displayDetails() {
		System.out.println("Student Name: "+name +
				           "\nStudent ID: "+id +
				           "\nCourse: "+course);
	}
}
public class Task3 {

	public static void main(String[] args) {
       Student s;
       Student s1;
       s = new EngineeringStudent("Ravi",101,"MCA");
       s.displayDetails();
       s1 = new EngineeringStudent("Kalyan",102,"IT");
       s1.displayDetails();
       
	}

}
