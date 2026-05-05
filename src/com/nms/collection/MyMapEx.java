package com.nms.collection;

import java.util.HashMap;
import java.util.Map;

public class MyMapEx {
	
	
	public static void main(String[] args) {
		Map<Integer,String> myMap = new HashMap<>();
		
		myMap.put(1, "Cricket");
		myMap.put(2, "Volley Ball");
		myMap.put(3, "Foot Ball");
		myMap.put(4, "Basket Ball");
		
		System.out.println(myMap);
		myMap.put(4, "Throw Ball");
		myMap.remove(3);
		
		
		
		myMap.replace(3,  "Badminton");
		System.out.println(myMap + " " + myMap.get(4));
		
		
		System.out.println("Keys" + myMap.keySet());
		System.out.println("Values " + myMap.values());
		
		
		System.out.println("entrySet " + myMap.entrySet());
		
		
		for(Map.Entry<Integer, String> entry : myMap.entrySet()) {
			
			System.out.print(entry);
			System.out.print(",  ");
		}
		
		
	}
	
	
	
	
	

}
