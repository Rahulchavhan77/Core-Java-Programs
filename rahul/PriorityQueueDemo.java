package com.rahul;



import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
       PriorityQueue<Integer> pg=new PriorityQueue<Integer>();
       pg.add(50);
       pg.add(30);
       pg.add(40);
       pg.add(70);
       pg.add(10);
       System.out.println(pg);
	}

}