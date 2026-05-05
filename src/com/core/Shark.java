package com.core;

public class Shark implements AnimalDoAble {
	
	
	String size;

	public Shark(String size) {
		this.size = size;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	@Override
	public void eat() {
		System.out.println(this.getSize() + "Shark -ieat everything");

	}

	@Override
	public void move() {
		System.out.println("A shark swims very fast");

	}

	@Override
	public void speak() {
		System.out.println("Imake happy sounds under water");

	}

}
