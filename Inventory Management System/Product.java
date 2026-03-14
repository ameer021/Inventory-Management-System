
public abstract class Product {

    private int    id;        // unique identifier assigned by the inventory system
    private String name;      // descriptive product name
    private int    quantity;  // number of units currently in stock
    private double price;     // unit selling price in Philippine Peso (PHP)


    /**
     * @param id       unique product ID (auto-assigned by InventorySystem)
     * @param name     name of the product
     * @param quantity initial number of units in stock (must be >= 0)
     * @param price    unit price in PHP (must be >= 0)
     */
    public Product(int id, String name, int quantity, double price) {
        this.id       = id;
        this.name     = name;
        this.quantity = quantity;
        this.price    = price;
    }

    /**
     * Returns the unique ID of this product.
     * @return the product ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the name of this product.
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the current stock quantity of this product.
     * @return the quantity in stock
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Returns the unit price of this product in PHP.
     * @return the price in Philippine Peso
     */
    public double getPrice() {
        return price;
    }

    /**
     * @param name the new product name; must not be null or blank
     */
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("  [!] Product name cannot be empty.");
        }
    }

    /**
     * @param quantity the new quantity (must be 0 or greater)
     */
    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("  [!] Quantity cannot be negative.");
        }
    }

    /**
     * @param price the new price in PHP (must be 0 or greater)
     */
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("  [!] Price cannot be negative.");
        }
    }

    public abstract void displayInfo();

    protected void displayBaseInfo() {
        System.out.println("  ID       : " + id);
        System.out.println("  Name     : " + name);
        System.out.println("  Quantity : " + quantity + " unit(s)");
        System.out.printf ("  Price    : PHP %.2f%n", price);
    }

    /**
     * @return a formatted string containing the product's key details
     */
    @Override
    public String toString() {
        return String.format("Product[id=%d, name='%s', qty=%d, price=PHP %.2f]",
                id, name, quantity, price);
    }
}
