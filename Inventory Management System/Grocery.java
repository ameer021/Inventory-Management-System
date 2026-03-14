
public class Grocery extends Product {

    private String expiryDate;  // expiry date stored as text in MM/DD/YYYY format
    private String category;    // product category (e.g., "Dairy", "Beverages", "Canned Goods")

    /**
     * @param id         unique product ID (auto-assigned by InventorySystem)
     * @param name       product name (e.g., "Fresh Whole Milk")
     * @param quantity   initial stock quantity (must be >= 0)
     * @param price      unit price in PHP (must be >= 0)
     * @param expiryDate expiry date in MM/DD/YYYY format
     * @param category   product category (e.g., "Dairy", "Canned Goods")
     */
    public Grocery(int id, String name, int quantity, double price,
                   String expiryDate, String category) {
        super(id, name, quantity, price); // INHERITANCE: reuse Product's constructor
        this.expiryDate = expiryDate;
        this.category   = category;
    }

    /**
     * Returns the expiry date of this grocery product.
     * @return the expiry date in MM/DD/YYYY format
     */
    public String getExpiryDate() {
        return expiryDate;
    }

    /**
     * Returns the category of this grocery product.
     * @return the product category (e.g., "Dairy", "Beverages")
     */
    public String getCategory() {
        return category;
    }

    /**
     * @param expiryDate the new expiry date in MM/DD/YYYY format;
     *                   must not be null or blank
     */
    public void setExpiryDate(String expiryDate) {
        if (expiryDate != null && !expiryDate.trim().isEmpty()) {
            this.expiryDate = expiryDate;
        } else {
            System.out.println("  [!] Expiry date cannot be empty.");
        }
    }

    /**
     * @param category the new category name; must not be null or blank
     */
    public void setCategory(String category) {
        if (category != null && !category.trim().isEmpty()) {
            this.category = category;
        } else {
            System.out.println("  [!] Category cannot be empty.");
        }
    }


    @Override
    public void displayInfo() {
        System.out.println("  Type     : Grocery");
        displayBaseInfo();                              // inherited from Product
        System.out.println("  Category : " + category);
        System.out.println("  Expires  : " + expiryDate);
    }

    /**
     * @return a formatted string containing key grocery details
     */
    @Override
    public String toString() {
        return String.format("Grocery[id=%d, name='%s', category='%s', expires='%s']",
                getId(), getName(), category, expiryDate);
    }
}
