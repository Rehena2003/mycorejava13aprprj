package com.core.exceptionexp;

import java.util.Scanner;

public class InvalidUserNameException extends Exception {
	public InvalidUserNameException(String message) {
		super(message);
	}
}
public class UserNameValidation {
	static void validateUserName(String userName) throws InvalidUserNameException {
		if (userName.length() < 8 || userName.length() >12) {
			throw new InvalidUserNameException("Username must be between 8 and 12 characters");
		}
		else {
			System.out.println("Valid Username");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter username: ");
		String userName = sc.nextLine();
		try {
			validateUserName(userName);
		}
		catch (InvalidUserNameException e) {
			System.out.println("Error : " + e.getMessage());
		}
		sc.close();
	}
}
	
					
				
				
					
			
				
				

			

		


	


