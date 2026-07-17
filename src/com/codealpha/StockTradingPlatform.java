package com.codealpha;

import java.util.Scanner;

public class StockTradingPlatform {
	 public static void main(String[] args) {


	        Scanner sc = new Scanner(System.in);


	        Stock stock = new Stock("TCS", 3500);

	        User user = new User("Nidhi", 10000);


	        stock.displayStock();


	        System.out.print("Enter shares to buy: ");
	        int buy = sc.nextInt();

	        user.buyStock(stock, buy);


	        user.showPortfolio();


	        System.out.print("\nEnter shares to sell: ");
	        int sell = sc.nextInt();

	        user.sellStock(stock, sell);


	        user.showPortfolio();


	        sc.close();
	    }

}
