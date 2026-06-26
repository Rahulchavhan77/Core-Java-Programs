package com.rahul;

public class stringmutable {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("java");
		sb.append("Programming");
		sb.insert(0, "Learn");
		sb.replace(6,10,"core");
		sb.delete(0, 6);
		sb.reverse();
		System.out.println(sb);
	}

}
