package com.ThowAndThrows;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidEmailException extends Exception{
	InvalidEmailException(String message){
		super(message);
	}
}

public class AgeAndMailCheck {
	
	static void registerUser(int age, String email) throws InvalidAgeException, InvalidEmailException{
		if(age>=18) {
			if(email.contains("@")) {
				 System.out.println("User is accepted");
		}else {
			throw new InvalidEmailException("Invalid email address");
		}
	}else {
		throw new InvalidAgeException("Age must be 18 or above");
	}
		
	}
	public static void main(String[] args) {
        try {
        	registerUser(21, "harry123@gmail.com");
        }catch(InvalidAgeException e) {
        	System.out.println(e.getMessage());
        }catch(InvalidEmailException e) {
        	System.out.println(e.getMessage());
        }
		
	}

}
