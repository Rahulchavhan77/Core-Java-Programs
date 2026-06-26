package com.rahul;

class Calculator{

public void add(int a,int b) {
	System.out.println(a+b);
	
	}
public void add (int a,int b,int c) {
	System.out.println(a+b+c);
}
}
public class Polymorphism_demo{
	public static void main(String[] args) {
		Calculator cal=new Calculator();
		cal.add(12,25);
		cal.add(13,34);
	}
}
