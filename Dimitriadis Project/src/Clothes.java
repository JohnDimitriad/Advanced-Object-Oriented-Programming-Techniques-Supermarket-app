/**
 * Represents a clothing product, which is a type of {@link Product}.
 * A clothing product has a category, which can be one of the following:
 * MENS, WOMENS, or KIDS.
 */
public class Clothes extends Product {
    public enum ClothesCategory { MENS, WOMENS, KIDS }

    private ClothesCategory category;

    /**
     * Constructs a Clothes object with the specified name, price, quantity, and category.
     *
     * @param name The name of the clothing product.
     * @param price The price of the clothing product.
     * @param quantity The quantity of the clothing product.
     * @param category The category of the clothing product, which must be one of the
     *                 {@link ClothesCategory} enum values (MENS, WOMENS, or KIDS).
     */
    public Clothes(String name, double price, int quantity, ClothesCategory category) {
        super(name, price, quantity);
        this.category = category;
    }

    /**
     * Gets the category of the clothing product.
     *
     * @return The category of the clothing product as a string representation of the {@link ClothesCategory} enum.
     */
    @Override
    public String getCategory() {
        return category.name();
    }

    /**
     * Sets the category of the clothing product.
     *
     * @param category The category to be set, which must be one of the {@link ClothesCategory} enum values.
     */
    public void setCategory(ClothesCategory category) {
        this.category = category;
    }
}
