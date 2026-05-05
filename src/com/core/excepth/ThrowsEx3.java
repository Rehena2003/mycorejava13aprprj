package com.core.excepth;

public class ThrowsEx3 {
	
	static void checkBalance(int bal) throws Exception {
		int minBal =3500;
		
		if ( bal < minBal) {
			throw new Exception(" Bal below minimum");
		}
		else {
			System.out.println(" Balance : " + bal + "is OK");
		}
	}
	
	public static void main(String[] argd) {
		try {
			checkBalance(4000);
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		try {
			
		    checkBalance(3000);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
