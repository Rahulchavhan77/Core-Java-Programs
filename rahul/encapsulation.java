package com.rahul;

class student{
	private String name;
private int age;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
	}



public class encapsulation {
	
	public static void main(String[] args) {
		student s = new student();
		s.setName("Rahul");
		s.setAge(23);   
		System.out.println(s.getName());
		System.out.println(s.getAge());
	
}
	}