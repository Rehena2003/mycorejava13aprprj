package com.core.excepth;

import com.core.myexception.InvalidAgeException;

public class ExceImpl {
	
	public static void ValidateAge(int age) throws InvalidAgeException {
		if (age <18) {
			troe new InvalidAgeException("You need to be a major for voter")
		}
		System.out.println("Valid age : " + age);
		
	}

	public static void main(String[] args) {
		
		ValidateAge(17);

	}

}
