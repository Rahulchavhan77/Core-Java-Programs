package com.rahul;

interface ATM1 {
    void withdraw();
    void show();
}

class SBI implements ATM1 {

    public void withdraw() {
        System.out.println("Money withdrawal is successful");
    }

    public void show() {
        System.out.println("Hello");
    }
}

public class Interface_demo {
    public static void main(String[] args) {

        ATM1 a = new SBI();   
        a.withdraw();
        a.show();
    }
}