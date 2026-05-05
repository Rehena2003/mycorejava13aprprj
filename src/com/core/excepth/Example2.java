package com.core.excepth;

public class Example2 {

	public static void main(String[] args) {
		
		int[] numbers = {1,2,3,4,5};
		
	try {
		System.out.println(" numbers[5] = " + numbers[5]);
		
	}
    catch (Exception e) {
    	System.out.println(" Exception caught : " +e);
    }
	finally {
		//may not execute - system.exit(), JVM crash, infinite loop before finally
		System.out.println(" Finally block....always executes ");
	}
	}

}
