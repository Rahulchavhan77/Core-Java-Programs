package com.rahul;

public class student {
	student(){
		System.out.println("Default");
	}
	student(String name){
		System.out.println("NAME:"+name);
	}
     student(String name , int age){
    	 System.out.println("NAME:"+name);
    	 System.out.println("AGE:"+age);

	}

	public static void main(String[] args) {
		student obj1=new student();
		student obj2=new student("Ethen");
		student obj3=new student("rahul",30);
		

	}

}