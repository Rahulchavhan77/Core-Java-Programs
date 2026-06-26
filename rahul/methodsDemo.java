package com.rahul;

public class methodsDemo {
	
	public void meta() {
	System.out.println("Hey Do You Do?");
}

	public void add(int a,int b) {//parameters
		System.out.println(a+b);
	}
	static int square(int n) {
		return n*n;
	}
	static void checkevenodd(int n) {
		if(n % 2==0) {
			System.out.println("even");
		}else {
			System.out.println("odd");
			
		}
	}
	public static void main(String[] args) {
	
		methodsDemo obj = new methodsDemo();
		obj.meta();
		obj.meta();
		obj.add(12,18);//arguments
		System.out.println(obj.square(10));
		obj.checkevenodd(8);
	}

}
