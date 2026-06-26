package com.rahul;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
 public static void main(String[] args) {
	LinkedHashMap<Integer,String> Students = new LinkedHashMap<Integer,String>();
	Students.put(104,"Rahul");
	Students.put(103,"Ethen");
    Students.put(102,"Sumit");
	Students.put(101,"Raghav");
	 System.out.println(Students);
}
}
