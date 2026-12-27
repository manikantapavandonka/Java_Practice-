package com.interfaces;
interface Employee{
	default void login() {
		System.out.println("Employee logged in");
	}
}
class Developer implements Employee{
	
}
class Manager implements Employee{
	@Override
	public void login() {
		System.out.println("Manager logged in with extra security");
	}
}
public class Task9 {

	public static void main(String[] args) {
      Employee e;
      e = new Developer();
      e.login();
      e = new Manager();
      e.login();
	}

}
