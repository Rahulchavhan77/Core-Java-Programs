package com.rahul;

import java.util.Scanner;

public class sumofn {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int num=sc.nextInt();
		int N=1;
		for(int i=1;i<=num;i++) {
        N = N*i;
	}
		System.out.println("number="+N);
	}
}
