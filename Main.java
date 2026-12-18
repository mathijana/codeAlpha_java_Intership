import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int shares = 0;
        double price = 500;
        int choice;

        System.out.println("STOCK TRADING PLATFORM");

        do {
            System.out.println("\n1. View Stock Price");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Stock Price: Rs." + price);
            }

            else if (choice == 2) {
                System.out.print("Enter shares to buy: ");
                int buy = sc.nextInt();

                double cost = buy * price;

                if (buy > 0 && cost <= balance) {
                    shares = shares + buy;
                    balance = balance - cost;
                    System.out.println("Stock purchased successfully!");
                } else {
                    System.out.println("Insufficient balance!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter shares to sell: ");
                int sell = sc.nextInt();

                if (sell > 0 && sell <= shares) {
                    shares = shares - sell;
                    balance = balance + sell * price;
                    System.out.println("Stock sold successfully!");
                } else {
                    System.out.println("Invalid shares!");
                }
            }

            else if (choice == 4) {
                System.out.println("Available Shares: " + shares);
                System.out.println("Balance: Rs." + balance);
                System.out.println("Total Value: Rs." + (shares * price));
            }

            else if (choice == 5) {
                System.out.println("Thank you!");
            }

            else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}