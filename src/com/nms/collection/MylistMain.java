package com.nms.collection;


import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class MylistMain {

	public static void main(String[] args) {
		List<String> fruits = new LinkedList<String>();
		
		
		fruits.add("Apple");
		fruits.add("Kiwi");
		fruits.add("Guava");
		fruits.add("Orange");
		fruits.add("Pineapple");

		
		fruits.add(1, "Grapes");
		fruits.add(6,"Pomegranate");
		fruits.set(0, "Green Apple");
		System.out.println(fruits.size() + " " + fruits + "\n" + fruits.get(3));
		
		Collections.sort(fruits);
		for( String i : fruits) {
			System.out.println(i);
		}
		
		
		System.out.println("Reverse the order");
		
		Collections.reverse(fruits);
		for( String i : fruits) {
			System.out.println(i);
		}

   }
}


