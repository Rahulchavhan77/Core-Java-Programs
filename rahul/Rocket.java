package com.rahul;

class FuelLoading extends Thread {
    public void run() {
        try {
            System.out.println("Fuel loading started...");
            Thread.sleep(3000);
            System.out.println("Fuel loading completed...");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class WeatherCheck extends Thread {
    public void run() {
        try {
            System.out.println("Weather check started...");
            Thread.sleep(3000);
            System.out.println("Weather check completed...");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Rocket {

    public static void main(String[] args) {

       
        FuelLoading fuel = new FuelLoading();
        WeatherCheck weather = new WeatherCheck();

        fuel.start();
        weather.start();

       
        try {
            fuel.join();
            weather.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

       
        System.out.println("\nALL SYSTEMS READY!");
        System.out.println("Launching in...");

        try {
            Thread.sleep(2000);
            System.out.println("3");
            Thread.sleep(1000);
            System.out.println("2");
            Thread.sleep(1000);
            System.out.println("1");
            Thread.sleep(1000);
            System.out.println("ROCKET LAUNCHED SUCCESSFULLY!");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}