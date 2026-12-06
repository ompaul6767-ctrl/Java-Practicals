import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private int accountNo;
    private String name;
    private double balance;
    private static int transactionCount = 0;

    static {
        System.out.println("ATM Started");
    }

    public Account(int accountNo, String name) {
        this.accountNo = accountNo;
        this.name = name;
        balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount.");
        }

        balance += amount;
        transactionCount++;

        System.out.println("Amount deposited successfully.");
    }

    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        balance -= amount;
        transactionCount++;

        System.out.println("Amount withdrawn successfully.");
    }

    public void showBalance() {
        System.out.println("Account holder: " + name);
        System.out.println("Balance = " + balance);
    }

    public static void showCount() {
        System.out.println("Total transactions = " + transactionCount);
    }
}

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account account = new Account(101, "Afreen");
        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance");
            System.out.println("4. Transaction Count");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        account.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        account.withdraw(sc.nextDouble());
                        break;

                    case 3:
                        account.showBalance();
                        break;

                    case 4:
                        Account.showCount();
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InsufficientBalanceException |
                     IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 5);

        sc.close();
    }
}