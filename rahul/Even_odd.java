package com.rahul;
import java.util.Scanner;
class Even_odd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
			System.out.println("Enter Number");
			int num = sc.nextInt();
			if(num%2==0) {
				System.out.println("Number is Even");
			}
				else {
					System.out.println("Number is odd");
				}
	}

}
