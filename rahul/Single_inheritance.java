package com.rahul;

//single inheritance
	class Single_inheritance{
	public void House() {
		System.out.println("1CR");
		
	}

	public void	Car() {
		System.out.println("Skoda octavia");
		
	}
}
 class child extends Single_inheritance  {
	 public static void main(String[] args) {
		child Akshay = new child();
		Akshay.House();
		Akshay.Car();
	}
 }