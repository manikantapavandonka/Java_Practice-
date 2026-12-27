package com.practice;

public class Task1 {
            String name;
            int id;
            double marks;
            
            Task1(String name, int id, double marks){
            	this.name=name;
            	this.id=id;
            	this.marks=marks;
            }
            
            void displayStudent(){
            	System.out.println("Name :"+name + "\nId :"+id + "\nMarks :"+marks);
            }
	public static void main(String[] args) {
		  Task1 obj = new Task1("krishna", 101, 85.0);
          obj.displayStudent();
	}

}
