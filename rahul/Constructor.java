package com.rahul;

public class Constructor {
 
	Constructor(){
		System.out.println("Hello im Constructor");
		
	}
	
	Constructor (int a,int b) {//parameters
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		Constructor obj = new Constructor ();
		Constructor r = new Constructor (12,24);
		
		
	}
	
}
