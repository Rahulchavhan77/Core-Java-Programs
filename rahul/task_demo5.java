package com.rahul;

class AreaCalculator {

    public int area(int side) {
        return side * side;
    }

    
    public int area(int length, int breadth) {
        return length * breadth;
    }
}

public class task_demo5 {
    public static void main(String[] args) {

        AreaCalculator obj = new AreaCalculator();

        int squareArea = obj.area(5);
        int rectangleArea = obj.area(4, 6);

        System.out.println("Square Area: " + squareArea);
        System.out.println("Rectangle Area: " + rectangleArea);
    }
}