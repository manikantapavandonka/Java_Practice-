package com.practice;
class animal{
	String name = "animal";
	void eat() {
		System.out.println("the animal is eating !");
	}
}
class dog extends animal{
	String breed = "labourdor";
	void bark() {
		System.out.println("the dog is barking");
	}
}
class cat extends animal{
	String color = "white";
	void meow() {
		System.out.println("the cat is meowing");
	}
}
public class Task3 {

	public static void main(String[] args) {
      dog obj1 = new dog();
      obj1.name = "dog";
      System.out.println("Name :"+obj1.name);
      obj1.eat();
      System.out.println("breed :"+obj1.breed);
      obj1.bark();
      System.out.println("------------------------------");
      cat obj2 = new cat();
      obj2.name="cat";
      System.out.println("Name :"+obj2.name);
      obj2.eat();
      System.out.println("color :"+obj2.color);
      obj2.meow();
	}

}
