package com.core;

public class MainJava {

	public static void main(String[] args) {
		
		
		Dog d = new Dog("Lhasa apso" , "Brown");
		
		Shark s = new Shark("Huge");
		
		
		
		d.eat();
		d.move();
		d.cannotDo();
		
		
		s.eat();
		s.speak();

	}

}
