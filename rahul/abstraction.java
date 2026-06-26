package com.rahul;

abstract class ATM{
	abstract void withdraw();
	
}

class HDFC extends ATM{
	void withdraw() {
		System.out.println("Money withdraw successfully");
		
	}
}
public class abstraction{
	public static void main(String[] args) {
		ATM obj=new HDFC();
		obj.withdraw();
	}
}