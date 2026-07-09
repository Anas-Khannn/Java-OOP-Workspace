import java.util.ArrayList;
import java.util.Scanner;

// Main Inventory Management System class
class InventoryManagementsystemsbc {

    // Static inner Item class (avoids duplicate class error)
    static class Item {
        private String name;
        private int quantity;
        private double price;

        public Item(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String getName() { return name; }
        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }

        public void setQuantity(int q) { this.quantity = q; }
        public void setPrice(double p) { this.price = p; }

        @Override
        public String toString() {
            return String.format("%-20s | Qty: %5d | Price: Rs.%8.2f | Value: Rs.%10.2f",
                    name, quantity, price, (quantity * price));
        }
    }

    private ArrayList<Item> inventory = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addItem() {
        System.out.print("\nEnter item name     : ");
        String name = scanner.nextLine().trim();

        if (searchItemByName(name) != null) {
            System.out.println("[!] Item already exists.");
            return;
        }

        System.out.print("Enter quantity      : ");
        int quantity = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter price (Rs.)   : ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        inventory.add(new Item(name, quantity, price));
        System.out.println("[✓] Item added successfully.");
    }

    public void updateQuantity() {
        System.out.print("\nEnter item name to update: ");
        String name = scanner.nextLine().trim();

        Item item = searchItemByName(name);
        if (item == null) {
            System.out.println("[!] Item not found.");
            return;
        }

        System.out.print("Enter new quantity: ");
        int newQty = Integer.parseInt(scanner.nextLine().trim());
        item.setQuantity(newQty);

        System.out.println("[✓] Quantity updated.");
    }

    public void removeItem() {
        System.out.print("\nEnter item name to remove: ");
        String name = scanner.nextLine().trim();

        Item item = searchItemByName(name);
        if (item == null) {
            System.out.println("[!] Item not found.");
            return;
        }

        inventory.remove(item);
        System.out.println("[✓] Item removed.");
    }

    public Item searchItemByName(String name) {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void searchItem() {
        System.out.print("\nEnter item name to search: ");
        String name = scanner.nextLine().trim();

        Item item = searchItemByName(name);
        if (item != null) {
            System.out.println(item);
        } else {
            System.out.println("[!] Item not found.");
        }
    }

    public void calculateTotalValue() {
        double total = 0;

        for (Item item : inventory) {
            total += item.getQuantity() * item.getPrice();
        }

        System.out.println("\nTotal Inventory Value: Rs. " + total);
    }

    public void displayAll() {
        if (inventory.isEmpty()) {
            System.out.println("\nNo items available.");
            return;
        }

        for (Item item : inventory) {
            System.out.println(item);
        }
    }

    public void run() {
        int choice;

        do {
            System.out.println("\n1. Add Item");
            System.out.println("2. Update Quantity");
            System.out.println("3. Remove Item");
            System.out.println("4. Search Item");
            System.out.println("5. Total Value");
            System.out.println("6. Display All");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addItem(); break;
                case 2: updateQuantity(); break;
                case 3: removeItem(); break;
                case 4: searchItem(); break;
                case 5: calculateTotalValue(); break;
                case 6: displayAll(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void main(String[] args) {
        new InventoryManagementsystemsbc().run();
    }
}