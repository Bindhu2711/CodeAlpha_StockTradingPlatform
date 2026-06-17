import java.util.*;

public class StockTradingPlatform {
    static Scanner sc = new Scanner(System.in);
    static Map<String, Double> market = new HashMap<>();
    static Map<String, Integer> portfolio = new HashMap<>();
    static double balance = 10000.00;

    public static void main(String[] args) {
        market.put("AAPL", 175.50);
        market.put("GOOGL", 138.20);
        market.put("MSFT", 415.00);
        market.put("TSLA", 248.75);
        market.put("AMZN", 185.30);

        int choice;
        do {
            System.out.println("\n=== Stock Trading Platform ===");
            System.out.printf("Balance: $%.2f%n", balance);
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Portfolio Performance");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: viewMarket(); break;
                case 2: buyStock(); break;
                case 3: sellStock(); break;
                case 4: viewPortfolio(); break;
                case 5: portfolioPerformance(); break;
                case 6: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    static void viewMarket() {
        System.out.println("\n--- Market Data ---");
        System.out.printf("%-10s %s%n", "Symbol", "Price");
        System.out.println("-------------------");
        for (Map.Entry<String, Double> entry : market.entrySet()) {
            System.out.printf("%-10s $%.2f%n", entry.getKey(), entry.getValue());
        }
    }

    static void buyStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = sc.nextLine().toUpperCase();
        if (!market.containsKey(symbol)) {
            System.out.println("Stock not found.");
            return;
        }
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt(); sc.nextLine();
        double cost = market.get(symbol) * qty;

        if (cost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= cost;
        portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + qty);
        System.out.printf("Bought %d shares of %s for $%.2f%n", qty, symbol, cost);
    }

    static void sellStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = sc.nextLine().toUpperCase();
        if (!portfolio.containsKey(symbol) || portfolio.get(symbol) == 0) {
            System.out.println("You don't own this stock.");
            return;
        }
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt(); sc.nextLine();

        if (qty > portfolio.get(symbol)) {
            System.out.println("Not enough shares.");
            return;
        }
        double earnings = market.get(symbol) * qty;
        balance += earnings;
        portfolio.put(symbol, portfolio.get(symbol) - qty);
        System.out.printf("Sold %d shares of %s for $%.2f%n", qty, symbol, earnings);
    }

    static void viewPortfolio() {
        System.out.println("\n--- Your Portfolio ---");
        if (portfolio.isEmpty()) {
            System.out.println("No stocks owned.");
            return;
        }
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            if (entry.getValue() > 0) {
                double value = market.get(entry.getKey()) * entry.getValue();
                System.out.printf("%-10s %d shares  $%.2f%n",
                    entry.getKey(), entry.getValue(), value);
            }
        }
    }

    static void portfolioPerformance() {
        double totalValue = 0;
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            totalValue += market.get(entry.getKey()) * entry.getValue();
        }
        System.out.println("\n=== Portfolio Performance ===");
        System.out.printf("Stock Value  : $%.2f%n", totalValue);
        System.out.printf("Cash Balance : $%.2f%n", balance);
        System.out.printf("Total Worth  : $%.2f%n", totalValue + balance);
    }
}