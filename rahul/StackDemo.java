package com.rahul;
import java.util.Stack;
public class StackDemo {

	public static void main(String[] args) {
		Stack<String> books = new Stack<String>();
		books.push("Java");
		
		books.push("Python");
		
		books.push("++");
		System.out.println("Books in Stack:" + books);
		
		//top book 
		System.out.println("Top Book:" + books.peek());
		
		//Remove books
		
		System.out.println("Removed Book: " + books.pop());

		//remainig books
		System.out.println("Remaning Books:" + books);
	}
	
	
}
