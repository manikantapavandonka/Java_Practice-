package com.ThowAndThrows;

class InvalidSalaryException extends Exception{
	InvalidSalaryException(String message){
		super(message);
	}
}

public class EmployeeSalaryValidation {
	
	static void validateSalary(double salary) throws InvalidSalaryException{
		if(salary<=0){
			throw new InvalidSalaryException("Salary must be greater than zero");
		}else if(salary<15000) {
			throw new InvalidSalaryException("Rejected");
		}else {
			System.out.println("Salary is valid");
		}
	}

	public static void main(String[] args) {
		
		try {
			validateSalary(14000.0);
		}catch(InvalidSalaryException e) {
			System.out.println(e.getMessage());
		}
	}

}
