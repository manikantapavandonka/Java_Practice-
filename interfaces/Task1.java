package com.interfaces;
interface Animal{
	void sound();
}
class Dog implements Animal{
	@Override
	public void sound() {
		System.out.println("Dog is barking");
	}
}
class Cat implements Animal{
	public void sound() {
		System.out.println("Cat is meowing");
	}
}
public class Task1 {

	public static void main(String[] args) {
           Dog obj = new Dog();
           obj.sound();
           Cat obj1 = new Cat();
           obj1.sound();
	}

}
