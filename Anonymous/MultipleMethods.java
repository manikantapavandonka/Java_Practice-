package com.Anonymous;
class Animal1{
	void eat() {
		System.out.println("Animal is eating");
	}
	void sleep() {
		System.out.println("Animal is sleeping");
	}
}
public class MultipleMethods {

	public static void main(String[] args) {
              Animal1 a =new Animal1(){
            	  @Override
            	  void eat() {
            		  System.out.println("Dog is eating");
            	  }
            	  @Override
            	  void sleep() {
            		  System.out.println("Dog is sleeping");
            	  }
              };
              a.eat();
              a.sleep();
	}

}
