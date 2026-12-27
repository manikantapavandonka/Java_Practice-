package com.oops;
class student{
	String name;
	int id;
	double marks;
	student(String name, int id, double marks){
		 
	}
	void display() {
		System.out.println("name: "+name + "\nId :"+id +"\nMarks :"+marks);
	}
}
public class Task1 {

	public static void main(String[] args) {
          student obj = new student("krishna",101,200.0);
          obj.display();
	}

}
