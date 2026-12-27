package com.practice;
   class Animal1{
	   void eat() {
		   System.out.println("fish is eating");
	   }
	   void swim() {
		   
	   }
   }
   class Fish extends Animal1{
	   @Override
	   void swim() {
		   System.out.println("fish is swiming");
	   }
   }
public class Task7 {

	public static void main(String[] args) {
      Animal1 obj = new Fish();
      obj.eat();
      obj.swim();
	}

}
