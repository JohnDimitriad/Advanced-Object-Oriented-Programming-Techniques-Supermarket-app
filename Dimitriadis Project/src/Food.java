/**
 * Represents a food product, which is a type of {@link Product}.
 * A food product has a category, which can be one of the following:
 * MEAT, VEGETABLES, or FRUITS.
 */
public class Food extends Product {
    public enum FoodCategory { MEAT, VEGETABLES, FRUITS }

    private FoodCategory category;

    /**
     * Constructs a Food object with the specified name, price, quantity, and category.
     *
     * @param name The name of the food product.
     * @param price The price of the food product.
     * @param quantity The quantity of the food product.
     * @param category The category of the food product, which must be one of the
     *                 {@link FoodCategory} enum values (MEAT, VEGETABLES, or FRUITS).
     */
    public Food(String name, double price, int quantity, FoodCategory category) {
        super(name, price, quantity);
        this.category = category;
    }

    /**
     * Gets the category of the food product.
     *
     * @return The category of the food product as a string representation of the {@link FoodCategory} enum.
     */
    @Override
    public String getCategory() {
        return category.name();
    }

    /**
     * Sets the category of the food product.
     *
     * @param category The category to be set, which must be one of the {@link FoodCategory} enum values.
     */
    public void setCategory(FoodCategory category) {
        this.category = category;
    }
}
