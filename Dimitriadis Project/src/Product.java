public abstract class Product {
    private String name;
    private double price;
    private int quantity;

    /**
     * Constructs a Product object with the specified name, price, and quantity.
     * also calculates VAT as part of the exercice
     *
     * @param name The name of the product.
     * @param price The price of the product.
     * @param quantity The quantity of the product.
     */
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Gets the name of the product.
     *
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the price of the product.
     *
     * @return The price of the product.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the quantity of the product.
     *
     * @return The quantity of the product.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the name of the product.
     *
     * @param name The new name for the product.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the price of the product.
     *
     * @param price The new price for the product.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Sets the quantity of the product.
     *
     * @param quantity The new quantity for the product.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Sets the category of the product. This method is intended to be overridden by subclasses.
     *
     * @param category The category of the product.
     */
    public void setCategory(Object category) {}

    /**
     * Gets the category of the product. This method is abstract and must be implemented by subclasses.
     *
     * @return The category of the product.
     */
    public abstract String getCategory();

    /**
     * Calculates the VAT for the product based on its category.
     * - 13% for food
     * - 24% for clothes or electronics
     *
     * @return The VAT amount for the product.
     */
    public double calculateVAT() {
        double vatRate = 0;

        if (this instanceof Food) {
            vatRate = 13.0; // 13% for food
        } else if (this instanceof Clothes || this instanceof Electronics) {
            vatRate = 24.0; // 24% for clothes and electronics
        }
        return price + (price * vatRate) / 100;
    }

    /**
     * Returns a string representation of the product with its details such as name, price, quantity, and category.
     *
     * @return A string representation of the product.
     */
    @Override
    public String toString() {
        return String.format("%s{name='%s', price=%.2f, quantity=%d, category=%s}",
                this.getClass().getSimpleName(), name, price, quantity, getCategory());
    }
}
