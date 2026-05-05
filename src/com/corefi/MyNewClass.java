package com.corefi;

public class MyNewClass {

	public static void main(String[] args) {
		
		int width = 100;
		
		// using anonymous class
		Drawable d = new Drawable() {
			public void draw(int val) {
				System.out.println(" Drawing with width " + width + "Val : " + val);
			}
		};
	d.draw(20);
	
	
	//using lambda expression
	
	Drawable d2 = (int v2) -> {
		System.out.println(" Lambda Expression Method v2 "+ v2+ " drawing with width " + width);
	};
	d2.draw(8000);

	}

}
