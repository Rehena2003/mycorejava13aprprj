package com.nms.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentListEx {

	public static void main(String[] args) {
		List<String> students = new ArrayList<>();
		
		
		students.add("Reshma");
		students.add("Somesh");
		students.add("Mahesh");
		students.add("Prabhas");
		students.add("Pawan");
		students.add("Priya");
		
		students.add(6, "Rehena");
		students.add(2, "Srinu");
		
		System.out.println(" Original List: " + students);
		
		Collections.sort(students);
		System.out.println(" Sorted List: " + students);
		
		Collections.reverse(students);
		System.out.println(" Reversed List: " +  students);
		
		System.out.println(" Contains 'Mahesh'? " + students.contains("Mahesh"));
		
		students.remove("Pawan");
		System.out.println(" After Removal: " + students);
		
		System.out.println(" Element at index 2: " + students.get(2));
		

	}

}
