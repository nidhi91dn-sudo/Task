package com.codealpha;

public class Stock {
	String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void displayStock() {
        System.out.println(name + " Price: " + price);
    }

}
