package programs.CashRegister;

import core.ProgramInterface;
import java.util.*;

/**
 * This class implements a simple cash register program
 * for CC20 OOP Activity Issue #64.
 *
 * Features:
 * - Item selection
 * - Calculates total cost
 * - Handles payment and change
 * - Prints receipt
 *
 * Author: Quake96
 */

public class CashRegisterProgram implements ProgramInterface {

    @Override
    public String getName() {
        return "Cash Register";
    }

    @Override
    public String getDescription() {
        return "A simple cash register.";
    }

    @Override
    public String getAuthor() {
        return "Quake96";
    }

    // ---------------- Inner Classes ----------------

    abstract class CashRegister {
        abstract void operate();
        abstract double calculate(double totalCost);
    }

    class Employee extends CashRegister {
        private Scanner scanner;

        public Employee(Scanner scanner) {
            this.scanner = scanner;
        }

        @Override
        public void operate() {
            System.out.println("\n(Employee operates the cash register)");
        }

        @Override
        public double calculate(double totalCost) {
            System.out.print("\nEnter payment amount: ");

            double payment;
            try {
                payment = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a number only.");
                scanner.nextLine(); // clear invalid input
                return calculate(totalCost);
            }

            if (payment < totalCost) {
                System.out.println("Insufficient payment.");
                return calculate(totalCost);
            }

            double change = payment - totalCost;
            System.out.println("Here is your change: $" + change);
            scanner.nextLine(); // consume leftover newline
            return change;
        }
    }

    class Receipt {
        Map<String, Double> items = new LinkedHashMap<>();

        public void addItem(String item, double price) {
            items.put(item, price);
        }

        public void printReceipt(List<String> selectedItems, double totalCost) {
            System.out.println("\n=-=-= RECEIPT =-=-=");
            for (String item : selectedItems) {
                System.out.println(item + " - $" + items.get(item));
            }
            System.out.println("-------------------");
            System.out.println("Total Cost: $" + totalCost);
            System.out.println("Thank you for shopping!");
        }
    }

    // ---------------- Main Program Logic ----------------

    @Override
    public void run() {
        Scanner scan = new Scanner(System.in);

        Receipt receipt = new Receipt();
        Employee employee = new Employee(scan);

        // Add items
        receipt.addItem("Space Wolves", 160.25);
        receipt.addItem("White Scars", 200.50);
        receipt.addItem("Dark Angels", 150.75);
        receipt.addItem("Necrons", 170.75);

        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println("Welcome to Lone Star Hobby Store! Here are the available items:");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        for (String item : receipt.items.keySet()) {
            System.out.println(item + " - $" + receipt.items.get(item));
        }

        List<String> selectedItems = new ArrayList<>();
        double totalCost = 0.0;

        while (true) {
            System.out.println("\nEnter the item you want to buy (or type 'done' to finish):");
            String choice = scan.nextLine().trim();

            if (choice.equalsIgnoreCase("done"))
                break;

            String matchedItem = null;
            for (String item : receipt.items.keySet()) {
                if (item.equalsIgnoreCase(choice)) {
                    matchedItem = item;
                    break;
                }
            }

            if (matchedItem != null) {
                if (!selectedItems.contains(matchedItem)) {
                    selectedItems.add(matchedItem);
                    totalCost += receipt.items.get(matchedItem);
                    System.out.println("Added " + matchedItem + " to your cart.");
                } else {
                    System.out.println("Item already in your cart.");
                }
            } else {
                System.out.println("Invalid item. Please choose a valid item.");
            }
        }

        System.out.println("\nTotal Cost: $" + totalCost);

        employee.operate();
        employee.calculate(totalCost);
        receipt.printReceipt(selectedItems, totalCost);

        scan.close();
    }
}
