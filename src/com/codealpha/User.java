package com.codealpha;

public class User {
	 String username;
	    double balance;
	    int shares = 0;

	    User(String username, double balance) {
	        this.username = username;
	        this.balance = balance;
	    }

	    void buyStock(Stock stock, int quantity) {

	        double cost = stock.price * quantity;

	        if(cost <= balance) {
	            balance -= cost;
	            shares += quantity;

	            System.out.println("Stock Bought Successfully");
	        }
	        else {
	            System.out.println("Insufficient Balance");
	        }
	    }


	    void sellStock(Stock stock, int quantity) {

	        if(quantity <= shares) {

	            balance += stock.price * quantity;
	            shares -= quantity;

	            System.out.println("Stock Sold Successfully");
	        }
	        else {
	            System.out.println("Not enough shares");
	        }
	    }


	    void showPortfolio() {

	    	System.out.println("\nPortfolio:");
	        System.out.println("User: " + username);
	        System.out.println("Shares: " + shares);
	        System.out.println("Balance: " + balance);
	    }  

}
