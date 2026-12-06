import java.util.Scanner;

interface ElectricityBill {
    double calculateBill(int units);
}

class InvalidUnitException extends Exception {
    public InvalidUnitException(String message) {
        super(message);
    }
}

class Domestic implements ElectricityBill {
    public double calculateBill(int units) {
        if (units <= 100) {
            return units * 3.0;
        } else if (units <= 200) {
            return 100 * 3.0 + (units - 100) * 5.0;
        } else {
            return 100 * 3.0 + 100 * 5.0 + (units - 200) * 7.0;
        }
    }
}

class Commercial implements ElectricityBill {
    public double calculateBill(int units) {
        if (units <= 100) {
            return units * 6.0;
        } else if (units <= 200) {
            return 100 * 6.0 + (units - 100) * 8.0;
        } else {
            return 100 * 6.0 + 100 * 8.0 + (units - 200) * 10.0;
        }
    }
}

public class ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Electricity Bill Generator");

            System.out.print("Enter customer name: ");
            String name = sc.nextLine();

            System.out.println("1. Domestic");
            System.out.println("2. Commercial");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            System.out.print("Enter electricity units: ");
            int units = Integer.parseInt(sc.nextLine());

            if (units < 0) {
                throw new InvalidUnitException("Units cannot be negative.");
            }

            ElectricityBill bill;

            if (choice == 1) {
                bill = new Domestic();
            } else if (choice == 2) {
                bill = new Commercial();
            } else {
                throw new IllegalArgumentException("Invalid category.");
            }

            double amount = bill.calculateBill(units);

            System.out.println("\nCustomer Name: " + name);
            System.out.println("Category: " +
                    (choice == 1 ? "Domestic" : "Commercial"));
            System.out.println("Units consumed: " + units);
            System.out.println("Total Bill: Rs. " + amount);

        } catch (InvalidUnitException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric input.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}