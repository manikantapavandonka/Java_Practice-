package com.abstraction;
 abstract class animal{
	 void eat() {
		 System.out.println("animal is eating");
	 }
	 void sleep() {
		 System.out.println("animal is sleeping");
	 }
	 abstract void sound();
 }
 class dog extends animal{
	 void sound() {
		 System.out.println("dog is barking");
	 }
 }
 class cat extends animal{
	 void sound() {
		 System.out.println("cat is meowing");
	 }
 }
public class Example1 {

	public static void main(String[] args) {
     dog obj =new dog();
     obj.eat();
     obj.sleep();
     obj.sound();
      cat obj1 = new cat();
      obj1.eat();
obj1.sleep();
      obj1.sound();
      }

}
