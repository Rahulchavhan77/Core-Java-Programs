package com.rahul;

public class exception {

	public static void main(String[] args) {
	
		int x = 10;
		int y = 0;
		try {
			int result = 10/0;
			System.out.println("Result");
		} catch (Exception e) {
			System.out.println("cannot be divide by zero");
		}
	}
}
