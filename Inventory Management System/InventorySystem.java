import java.util.ArrayList;
import java.util.Scanner;


public class InventorySystem {

    private static ArrayList<Product> inventory = new ArrayList<>();

    /** Shared Scanner instance used for reading all console input. */
    private static Scanner scanner = new Scanner(System.in);

    private static int nextId = 1;


    private static final String DIVIDER = "  ----------------------------------------";


    /**
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {

        // Pre-load two sample products so the inventory is not empty on first run
        preloadSampleData();

        // Display the welcome banner exactly once at program startup
        printWelcomeBanner();

        int choice;

        // Main program loop — keeps running until the user selects 0 (Exit)
        do {
            printMainMenu();
            choice = readInt("  Enter choice: ");

            // Switch statement routes each menu option to its feature method
            switch (choice) {
                case 1 -> addElectronics();
                case 2 -> addGrocery();
                case 3 -> viewAllProducts();
                case 4 -> searchById();
                case 5 -> viewSummary();
                case 0 -> System.out.println("\n  Goodbye! Thank you for using the Inventory System.\n");
                default -> System.out.println("\n  [!] Invalid option. Please choose a number from the menu.");
            }

        } while (choice != 0);

        scanner.close(); // release the Scanner resource before exiting
    }


    private static void printWelcomeBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║     INVENTORY MANAGEMENT SYSTEM      ║");
        System.out.println("  ║      Object-Oriented Programming     ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.println("  ║  System initialized successfully.    ║");
        System.out.println("  ║  2 sample products have been loaded. ║");
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    /**
     * Prints the main navigation menu with the current product count.
     * Called at the start of every loop iteration so the stock count is
     * always up-to-date after each add or delete operation.
     */
    private static void printMainMenu() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║           M A I N   M E N U          ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.printf ("  ║  Total Products in Stock: %-10d║%n", inventory.size());
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.println("  ║  [1] Add Electronics Product         ║");
        System.out.println("  ║  [2] Add Grocery Product             ║");
        System.out.println("  ║  [3] View All Products               ║");
        System.out.println("  ║  [4] Search Product by ID            ║");
        System.out.println("  ║  [5] Inventory Summary               ║");
        System.out.println("  ║  [0] Exit                            ║");
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    private static void addElectronics() {
        System.out.println("\n  ── Add Electronics Product ─────────────");

        String name     = readString      ("  Product Name      : ");
        int    quantity = readPositiveInt ("  Quantity          : ");
        double price    = readPositiveDouble("  Price (PHP)       : ");
        String brand    = readString      ("  Brand             : ");
        int    warranty = readPositiveInt ("  Warranty (months) : ");

        // Create a new Electronics object — nextId++ assigns the current ID
        // and then increments the counter for the next product
        Electronics product = new Electronics(nextId++, name, quantity, price, brand, warranty);
        inventory.add(product); // store the object in the ArrayList

        System.out.println("\n  [✓] Electronics product added successfully! (ID: " + product.getId() + ")");
    }


    private static void addGrocery() {
        System.out.println("\n  ── Add Grocery Product ─────────────────");

        String name     = readString      ("  Product Name       : ");
        int    quantity = readPositiveInt ("  Quantity           : ");
        double price    = readPositiveDouble("  Price (PHP)        : ");
        String category = readString      ("  Category           : ");
        String expiry   = readString      ("  Expiry (MM/DD/YYYY): ");

        // Create a new Grocery object — nextId++ assigns the current ID
        // and then increments the counter for the next product
        Grocery product = new Grocery(nextId++, name, quantity, price, expiry, category);
        inventory.add(product); // store the object in the ArrayList

        System.out.println("\n  [✓] Grocery product added successfully! (ID: " + product.getId() + ")");
    }

    private static void viewAllProducts() {
        System.out.println("\n  ══ All Products ════════════════════════");

        if (inventory.isEmpty()) {
            System.out.println("  No products found. Please add a product first.");
            return;
        }

        // Iterate over all products using a for-each loop
        for (Product p : inventory) {
            System.out.println(DIVIDER);
            p.displayInfo(); // POLYMORPHIC CALL — Java picks the right version at runtime
        }
        System.out.println(DIVIDER);
        System.out.println("  Total: " + inventory.size() + " product(s) listed.");
    }

    private static void searchById() {
        System.out.println("\n  ── Search Product by ID ────────────────");
        int searchId = readInt("  Enter Product ID  : ");

        boolean found = false;

        // Linear search: loop through every product until a match is found
        for (Product p : inventory) {
            if (p.getId() == searchId) {
                System.out.println();
                System.out.println(DIVIDER);
                p.displayInfo(); // POLYMORPHIC CALL — correct subclass version runs
                System.out.println(DIVIDER);
                found = true;
                break; // exit loop immediately once the product is found
            }
        }

        // If-statement: handle the case where no matching product was found
        if (!found) {
            System.out.println("\n  [!] No product found with ID: " + searchId);
        }
    }


    private static void viewSummary() {
        System.out.println("\n  ══ Inventory Summary ═══════════════════");

        int    electronicsCount = 0;
        int    groceryCount     = 0;
        double totalStockValue  = 0.0;

        for (Product p : inventory) {

            // Use instanceof to identify the actual subclass of each Product object
            if (p instanceof Electronics) {
                electronicsCount++;
            } else if (p instanceof Grocery) {
                groceryCount++;
            }

            // Accumulate total stock value: price × quantity for each product
            totalStockValue += p.getPrice() * p.getQuantity();
        }

        System.out.println(DIVIDER);
        System.out.println("  Electronics Products  : " + electronicsCount);
        System.out.println("  Grocery Products      : " + groceryCount);
        System.out.println("  Total Products        : " + inventory.size());
        System.out.println(DIVIDER);
        System.out.printf ("  Total Stock Value     : PHP %.2f%n", totalStockValue);
        System.out.println(DIVIDER);
    }


    private static void preloadSampleData() {
        inventory.add(new Electronics(nextId++, "Samsung Galaxy A55", 10, 19999.00, "Samsung",     12));
        inventory.add(new Grocery    (nextId++, "Fresh Whole Milk",    50,    89.50, "12/31/2025", "Dairy"));
    }

    /**
     * @param prompt the label to display before reading input
     * @return the validated integer entered by the user
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid whole number.");
            }
        }
    }

    /**
     * @param prompt the label to display before reading input
     * @return a validated integer that is 0 or greater
     */
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("  [!] Value must be 0 or greater.");
        }
    }

    /**
     * @param prompt the label to display before reading input
     * @return a validated double that is 0 or greater
     */
    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("  [!] Value must be 0 or greater.");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number (e.g., 99.99).");
            }
        }
    }

    /**
     * @param prompt the label to display before reading input
     * @return a trimmed, non-empty String entered by the user
     */
    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("  [!] This field cannot be empty.");
        }
    }
}
