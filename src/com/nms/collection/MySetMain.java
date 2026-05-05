package com.nms.collection;



import java.util.TreeSet;

public class MySetMain {

	public static void main(String[] args) {
		var colors = new TreeSet<String>();
		
		
		
		colors.add("Red");
		colors.add("Blue");
		colors.add("Green");
		colors.add("Black");
		colors.add("White");
		colors.add("Red");
		
		System.out.println(colors.size() + " " + colors.getLast());
		for(String i : colors) {
			System.out.println(i);
		}

	}

}
