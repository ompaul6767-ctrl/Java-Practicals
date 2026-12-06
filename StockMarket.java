class Stock {
    private int shares = 10;

    public synchronized void buyShares(String name, int quantity) {

        System.out.println(name + " wants to buy " + quantity + " shares.");

        if (quantity > 0 && quantity <= shares) {
            shares -= quantity;

            System.out.println(name + " purchased shares successfully.");
            System.out.println("Remaining shares: " + shares);

        } else {
            System.out.println("Sorry " + name + ", shares are not available.");
        }

        System.out.println();
    }
}

class Buyer extends Thread {
    private Stock stock;
    private int quantity;

    Buyer(Stock stock, String name, int quantity) {
        super(name);
        this.stock = stock;
        this.quantity = quantity;
    }

    public void run() {
        stock.buyShares(getName(), quantity);
    }
}

public class StockMarket {
    public static void main(String[] args) {

        Stock stock = new Stock();

        Buyer b1 = new Buyer(stock, "Buyer 1", 4);
        Buyer b2 = new Buyer(stock, "Buyer 2", 5);
        Buyer b3 = new Buyer(stock, "Buyer 3", 3);

        b1.start();
        b2.start();
        b3.start();

        try {
            b1.join();
            b2.join();
            b3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}