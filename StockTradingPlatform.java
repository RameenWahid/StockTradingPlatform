/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.salon.assignmenttask;

/**
 *
 * @author Rameen
 */
import java.util.ArrayList;
import java.util.Scanner;

class Stock {
    String symbol;
    String company;
    double price;

    Stock(String symbol, String company, double price) {
        this.symbol = symbol;
        this.company = company;
        this.price = price;
    }

    void display() {
        System.out.printf("%-10s %-15s $%.2f\n", symbol, company, price);
    }
}

class Holding {
    String symbol;
    int quantity;
    double price;

    Holding(String symbol, int quantity, double price) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }
}

class Transaction {
    String type;
    String symbol;
    int quantity;
    double total;

    Transaction(String type, String symbol, int quantity, double total) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.total = total;
    }

    void display() {
        System.out.println(type + " | " + symbol + " | " + quantity + " Shares | $" + total);
    }
}

class User {
    double balance;
    ArrayList<Holding> portfolio;
    ArrayList<Transaction> history;

    User(double balance) {
        this.balance = balance;
        portfolio = new ArrayList<>();
        history = new ArrayList<>();
    }

    void buyStock(ArrayList<Stock> market, Scanner sc) {
        System.out.print("Enter Stock Symbol: ");
        String symbol = sc.next().toUpperCase();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        for (Stock stock : market) {
            if (stock.symbol.equals(symbol)) {
                double cost = stock.price * qty;

                if (cost > balance) {
                    System.out.println("Insufficient Balance!");
                    return;
                }

                balance -= cost;

                boolean found = false;
                for (Holding h : portfolio) {
                    if (h.symbol.equals(symbol)) {
                        h.quantity += qty;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    portfolio.add(new Holding(symbol, qty, stock.price));
                }

                history.add(new Transaction("BUY", symbol, qty, cost));

                System.out.println("Stock Purchased Successfully!");
                return;
            }
        }

        System.out.println("Stock Not Found!");
    }

    void sellStock(ArrayList<Stock> market, Scanner sc) {
        System.out.print("Enter Stock Symbol: ");
        String symbol = sc.next().toUpperCase();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        for (Holding h : portfolio) {
            if (h.symbol.equals(symbol)) {

                if (h.quantity < qty) {
                    System.out.println("Not Enough Shares!");
                    return;
                }

                double price = 0;

                for (Stock s : market) {
                    if (s.symbol.equals(symbol)) {
                        price = s.price;
                        break;
                    }
                }

                double amount = qty * price;
                h.quantity -= qty;
                balance += amount;

                history.add(new Transaction("SELL", symbol, qty, amount));

                System.out.println("Stock Sold Successfully!");
                return;
            }
        }

        System.out.println("Stock Not Found in Portfolio!");
    }

    void showPortfolio() {
        System.out.println("\n------ Portfolio ------");

        if (portfolio.isEmpty()) {
            System.out.println("No Stocks Owned.");
        } else {

            double total = 0;

            for (Holding h : portfolio) {
                double value = h.quantity * h.price;
                total += value;

                System.out.println(h.symbol + " | Shares: " + h.quantity + " | Value: $" + value);
            }

            System.out.println("Portfolio Value: $" + total);
        }

        System.out.println("Balance: $" + balance);
    }

    void showHistory() {

        System.out.println("\n------ Transaction History ------");

        if (history.isEmpty()) {
            System.out.println("No Transactions Yet.");
            return;
        }

        for (Transaction t : history) {
            t.display();
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("AAPL", "Apple", 180));
        market.add(new Stock("GOOG", "Google", 2800));
        market.add(new Stock("TSLA", "Tesla", 250));
        market.add(new Stock("MSFT", "Microsoft", 400));

        User user = new User(10000);

        int choice;

        do {

            System.out.println("\n====== STOCK TRADING PLATFORM ======");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks");
                    System.out.println("-----------------------------");

                    for (Stock s : market)
                        s.display();

                    break;

                case 2:
                    user.buyStock(market, sc);
                    break;

                case 3:
                    user.sellStock(market, sc);
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    user.showHistory();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}