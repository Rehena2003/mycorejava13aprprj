package com.core.excepth;

public class ExHanslingEx {

	public static void main(String[] args) {
		
		
		int a = 12;
		int b = 7, res =0 ;
		
		try {
		    res = a/(b-5);
		    System.out.println(" Result = " + res);

		}
		
		catch (Exception e) {
			System.out.println("Error : Div by zero");
		}
		
		
	}

	public static void main(String[] args) {
		e.printStackTrace();
	}

}
