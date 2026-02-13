/**
 * Represents an electronic product, which is a type of {@link Product}.
 * An electronic product has a category, which can be one of the following:
 * FRIDGES, WASHING_MACHINES, or MICROWAVES.
 */
public class Electronics extends Product {
    public enum ElectronicsCategory { FRIDGES, WASHING_MACHINES, MICROWAVES }

    private ElectronicsCategory category;

    /**
     * Constructs an Electronics object with the specified name, price, quantity, and category.
     *
     * @param name The name of the electronic product.
     * @param price The price of the electronic product.
     * @param quantity The quantity of the electronic product.
     * @param category The category of the electronic product, which must be one of the
     *                 {@link ElectronicsCategory} enum values (FRIDGES, WASHING_MACHINES, or MICROWAVES).
     */
    public Electronics(String name, double price, int quantity, ElectronicsCategory category) {
        super(name, price, quantity);
        this.category = category;
    }

    /**
     * Gets the category of the electronic product.
     *
     * @return The category of the electronic product as a string representation of the {@link ElectronicsCategory} enum.
     */
    @Override
    public String getCategory() {
        return category.name();
    }

    /**
     * Sets the category of the electronic product.
     *
     * @param category The category to be set, which must be one of the {@link ElectronicsCategory} enum values.
     */
    public void setCategory(ElectronicsCategory category) {
        this.category = category;
    }
}
