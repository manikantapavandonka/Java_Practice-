package com.Anonymous;
class Animal{
	void sound() {
		System.out.println("Animal is making sound");
	}
}
public class Dog {

	public static void main(String[] args) {
		
		Animal a = new Animal() {
			@Override
			void sound() {
				System.out.println("Dog is Barking");
			}
			
		};
a.sound();
	}

}
