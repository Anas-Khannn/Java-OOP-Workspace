import java.util.ArrayList;
import java.util.Scanner;

// ── Base Class: Item ──────────────────────────────────────────
class Item {
    protected String itemID;
    protected String itemName;
    protected int quantity;
    private static int totalItems = 0;

    public Item(String itemID, String itemName, int quantity) {
        this.itemID    = itemID;
        this.itemName  = itemName;
        this.quantity  = quantity;
        totalItems++;
    }

    public static int getTotalItems() { return totalItems; }

    public String getItemID()   { return itemID;   }
    public String getItemName() { return itemName; }
    public int    getQuantity() { return quantity; }

    public void addStock(int amount) { quantity += amount; }

    @Override
    public String toString() {
        return "Item ID   : " + itemID   + "\n" +
                "Item Name : " + itemName + "\n" +
                "Quantity  : " + quantity;
    }
}

// ── Subclass: Electronics ─────────────────────────────────────
class Electronics extends Item {
    private int warrantyPeriod;

    public Electronics(String itemID, String itemName, int quantity, int warrantyPeriod) {
        super(itemID, itemName, quantity);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public String toString() {
        return "[ ELECTRONICS ]\n" +
                super.toString()    + "\n" +
                "Warranty  : " + warrantyPeriod + " year(s)";
    }
}

// ── Subclass: Groceries ───────────────────────────────────────
class Groceries extends Item {
    private String expirationDate;

    public Groceries(String itemID, String itemName, int quantity, String expirationDate) {
        super(itemID, itemName, quantity);
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "[ GROCERIES ]\n"  +
                super.toString()   + "\n" +
                "Expires   : " + expirationDate;
    }
}

// ── Main Class ────────────────────────────────────────────────
public class InventoryManagementSystem {

    static ArrayList<Item> inventory = new ArrayList<>();

    // Find item by ID
    static Item findItem(String id) {
        for (Item item : inventory)
            if (item.getItemID().equalsIgnoreCase(id)) return item;
        return null;
    }

    // Add new item
    static void addItem(Scanner sc) {
        System.out.println("\nSelect Item Type:");
        System.out.println("  1. Electronics");
        System.out.println("  2. Groceries");
        System.out.print("Enter your choice (1-2): ");
        String type = sc.nextLine().trim();

        System.out.print("Enter Item ID   : ");
        String id = sc.nextLine().trim();

        if (findItem(id) != null) {
            System.out.println("  Item with this ID already exists!\n");
            return;
        }

        System.out.print("Enter Item Name : ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Quantity  : ");
        int qty = Integer.parseInt(sc.nextLine().trim());

        if (type.equals("1")) {
            System.out.print("Enter Warranty Period (years): ");
            int warranty = Integer.parseInt(sc.nextLine().trim());
            inventory.add(new Electronics(id, name, qty, warranty));
        } else if (type.equals("2")) {
            System.out.print("Enter Expiration Date (DD-MM-YYYY): ");
            String expiry = sc.nextLine().trim();
            inventory.add(new Groceries(id, name, qty, expiry));
        } else {
            System.out.println("  Invalid type selected.\n");
            return;
        }

        System.out.println("  Item added successfully! Total items in inventory: "
                + Item.getTotalItems() + "\n");
    }

    // Add stock to existing item
    static void addStock(Scanner sc) {
        if (inventory.isEmpty()) {
            System.out.println("  No items in inventory yet.\n");
            return;
        }
        System.out.print("Enter Item ID to add stock: ");
        String id = sc.nextLine().trim();
        Item item = findItem(id);
        if (item == null) {
            System.out.println("  Item not found!\n");
            return;
        }
        System.out.print("Enter quantity to add     : ");
        int amount = Integer.parseInt(sc.nextLine().trim());
        item.addStock(amount);
        System.out.println("  Stock updated! New quantity of '"
                + item.getItemName() + "': " + item.getQuantity() + "\n");
    }

    // Display all items using polymorphism
    static void showAllItems() {
        if (inventory.isEmpty()) {
            System.out.println("  Inventory is empty.\n");
            return;
        }
        System.out.println("\n========== INVENTORY RECORDS ==========");
        for (Item item : inventory) {      // Item reference — polymorphism
            System.out.println("----------------------------------------");
            System.out.println(item);      // Calls overridden toString()
        }
        System.out.println("========================================");
        System.out.println("Total Items in Inventory: " + Item.getTotalItems() + "\n");
    }

    // ── Main ──────────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("  Welcome to Anas Inventory Management System");
        System.out.println("==========================================\n");

        int choice = 0;
        do {
            System.out.println("1. Add Item");
            System.out.println("2. Add Stock");
            System.out.println("3. Show All Items");
            System.out.println("4. Exit");
            System.out.print("Please select an option (1-4): ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Enter a number between 1 and 4.\n");
                continue;
            }

            switch (choice) {
                case 1: addItem(sc);    break;
                case 2: addStock(sc);   break;
                case 3: showAllItems(); break;
                case 4:
                    System.out.println("\n  Thank you for using Anas Inventory Management System!");
                    System.out.println("  Total items registered: " + Item.getTotalItems());
                    break;
                default:
                    System.out.println("  Invalid choice. Please try again.\n");
            }

        } while (choice != 4);

        sc.close();
    }
}