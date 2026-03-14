
public class Electronics extends Product {

    private String brand;           // manufacturer name (e.g., "Samsung", "Sony")
    private int    warrantyMonths;  // length of manufacturer warranty in months


    /**
     *
     * @param id             unique product ID (auto-assigned by InventorySystem)
     * @param name           product name (e.g., "Samsung Galaxy A55")
     * @param quantity       initial stock quantity (must be >= 0)
     * @param price          unit price in PHP (must be >= 0)
     * @param brand          manufacturer or brand name
     * @param warrantyMonths manufacturer warranty duration in months (must be >= 0)
     */
    public Electronics(int id, String name, int quantity, double price,
                       String brand, int warrantyMonths) {
        super(id, name, quantity, price); // INHERITANCE: reuse Product's constructor
        this.brand          = brand;
        this.warrantyMonths = warrantyMonths;
    }

    /**
     * Returns the brand or manufacturer name of this electronics product.
     * @return the brand name
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Returns the warranty duration for this electronics product.
     * @return the warranty period in months
     */
    public int getWarrantyMonths() {
        return warrantyMonths;
    }


    /**
     * @param brand the new brand name; must not be null or blank
     */
    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand;
        } else {
            System.out.println("  [!] Brand name cannot be empty.");
        }
    }

    /**
     * @param months the new warranty period in months (must be 0 or greater)
     */
    public void setWarrantyMonths(int months) {
        if (months >= 0) {
            this.warrantyMonths = months;
        } else {
            System.out.println("  [!] Warranty months cannot be negative.");
        }
    }


    @Override
    public void displayInfo() {
        System.out.println("  Type     : Electronics");
        displayBaseInfo();                              // inherited from Product
        System.out.println("  Brand    : " + brand);
        System.out.println("  Warranty : " + warrantyMonths + " month(s)");
    }


    /**
     * @return a formatted string containing key electronics details
     */
    @Override
    public String toString() {
        return String.format("Electronics[id=%d, name='%s', brand='%s', warranty=%d month(s)]",
                getId(), getName(), brand, warrantyMonths);
    }
}
