package com.rahul;


	class Women{
		public void work() {
			System.out.println("Women is working");
			
		}

}

	class Teacher extends Women {
		public void work() {
			System.out.println("Teacher is Teaching");
		}
	}
	public class polymorphism_demo2{
		public static void main(String[] args) {
			Women obj = new Women();
			obj.work();
		}
	}