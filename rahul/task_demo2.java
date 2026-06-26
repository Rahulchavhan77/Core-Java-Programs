package com.rahul;

public class task_demo2 {
	task_demo2(){
		System.out.println("STUDENT INFO");
	}
	task_demo2(String name,int age){
		System.out.println("name:"+name);
		System.out.println("age:"+age);
	}
	public static void main(String[] args) {
		task_demo2 studen1=new task_demo2 ("Rahul:",19);
		task_demo2 studen2=new task_demo2 ("Ethen:",23);
	}
	
}
