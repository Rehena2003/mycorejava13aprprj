package com.core;

public class Dog implements AnimalDoAble {
	
	String breed;
	String colour;
	

	public Dog(String breed, String colour) {
		this.breed = breed;
		this.colour = colour;
	}

	@Override
	public void eat() {
		System.out.println(this.getClass() + " I love non-veg ");

	}

	@Override
	public void move() {
		System.out.println("I walk and run...swim too");

	}

	@Override
	public void speak() {
		System.out.println("I brak");

	}
	
	public void cannotDo() {
		System.out.println(this.getClass() + " cannot fly ");
	}
}
