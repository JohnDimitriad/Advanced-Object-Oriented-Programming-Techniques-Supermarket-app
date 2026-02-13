import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.*;
import java.util.List;

/**
 * An application to manage a supermarket inventory.
 * Provides functionality to add, edit, delete, search, sort, and save/load products to/from files.
 */
public class SupermarketApp {
    private JFrame frame;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private List<Product> products = new ArrayList<>();
    private DefaultTableModel searchModel;

    /**
     * Entry point for the application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            IDandPasswords credentials = new IDandPasswords();
            new LoginPage(credentials.getLogininfo(), new SupermarketApp());
        });
    }

    /**
     * Displays the main product management screen.
     */
    public void showProductManagementScreen() {
        frame = new JFrame("Product Management");
        frame.setSize(1200, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"Name", "Price", "Quantity", "Category"}, 0);
        productTable = new JTable(tableModel);
        loadProductsToTable();

        JScrollPane scrollPane = new JScrollPane(productTable);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addfoodButton = new JButton("Add a Food Product");
        JButton addclothesButton = new JButton("Add a Clothes Product");
        JButton addelectronicsButton = new JButton("Add an Electronics Product");
        JButton editButton = new JButton("Edit Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton searchButton = new JButton("Search");
        JButton sortButton = new JButton("Sort");
        JButton saveButton = new JButton("Save to File");
        JButton loadButton = new JButton("Load from File");

        addfoodButton.addActionListener(this::addFood);
        addclothesButton.addActionListener(this::addClothes);
        addelectronicsButton.addActionListener(this::addElectronics);
        editButton.addActionListener(this::editProduct);
        deleteButton.addActionListener(this::deleteProduct);
        searchButton.addActionListener(this::searchProduct);
        sortButton.addActionListener(this::showSortOptions);
        saveButton.addActionListener(this::saveProductsToFile);
        loadButton.addActionListener(this::loadProductsFromFile);

        buttonPanel.add(addfoodButton);
        buttonPanel.add(addclothesButton);
        buttonPanel.add(addelectronicsButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Adds a new food product to the inventory.
     *
     * @param e the action event
     */
    private void addFood(ActionEvent e) {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();
        JComboBox<Food.FoodCategory> categoryBox = new JComboBox<>(Food.FoodCategory.values());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryBox);

        int result = JOptionPane.showConfirmDialog(frame, inputPanel, "Add New Food Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                Food.FoodCategory category = (Food.FoodCategory) categoryBox.getSelectedItem();

                products.add(new Food(name, price, quantity, category));
                loadProductsToTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Adds a new clothes product to the inventory.
     *
     * @param e the action event
     */
    private void addClothes(ActionEvent e) {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();
        JComboBox<Clothes.ClothesCategory> categoryBox = new JComboBox<>(Clothes.ClothesCategory.values());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryBox);

        int result = JOptionPane.showConfirmDialog(frame, inputPanel, "Add New Clothes Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                Clothes.ClothesCategory category = (Clothes.ClothesCategory) categoryBox.getSelectedItem();

                products.add(new Clothes(name, price, quantity, category));
                loadProductsToTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Adds a new electronics product to the inventory.
     *
     * @param e the action event
     */
    private void addElectronics(ActionEvent e) {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();
        JComboBox<Electronics.ElectronicsCategory> categoryBox = new JComboBox<>(Electronics.ElectronicsCategory.values());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryBox);

        int result = JOptionPane.showConfirmDialog(frame, inputPanel, "Add New Electronics Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                Electronics.ElectronicsCategory category = (Electronics.ElectronicsCategory) categoryBox.getSelectedItem();

                products.add(new Electronics(name, price, quantity, category));
                loadProductsToTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Edits the selected product in the inventory.
     *
     * @param e the action event
     */
    private void editProduct(ActionEvent e) {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(frame, "Please select a product to edit.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Product selectedProduct = products.get(selectedRow);

        JTextField nameField = new JTextField(selectedProduct.getName());
        JTextField priceField = new JTextField(String.valueOf(selectedProduct.getPrice()));
        JTextField quantityField = new JTextField(String.valueOf(selectedProduct.getQuantity()));
        JComboBox<?> categoryBox = null;

        if (selectedProduct instanceof Food) {
            Food food = (Food) selectedProduct;
            categoryBox = new JComboBox<>(Food.FoodCategory.values());
            categoryBox.setSelectedItem(food.getCategory());
        } else if (selectedProduct instanceof Clothes) {
            Clothes clothes = (Clothes) selectedProduct;
            categoryBox = new JComboBox<>(Clothes.ClothesCategory.values());
            categoryBox.setSelectedItem(clothes.getCategory());
        } else if (selectedProduct instanceof Electronics) {
            Electronics electronics = (Electronics) selectedProduct;
            categoryBox = new JComboBox<>(Electronics.ElectronicsCategory.values());
            categoryBox.setSelectedItem(electronics.getCategory());
        }

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);
        if (categoryBox != null) {
            inputPanel.add(new JLabel("Category:"));
            inputPanel.add(categoryBox);
        }

        int result = JOptionPane.showConfirmDialog(frame, inputPanel, "Edit Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                selectedProduct.setName(name);
                selectedProduct.setPrice(price);
                selectedProduct.setQuantity(quantity);

                if (categoryBox != null) {
                    Object selectedCategory = categoryBox.getSelectedItem();
                    if (selectedProduct instanceof Food && selectedCategory instanceof Food.FoodCategory) {
                        Food food = (Food) selectedProduct;
                        food.setCategory((Food.FoodCategory) selectedCategory);
                    } else if (selectedProduct instanceof Clothes && selectedCategory instanceof Clothes.ClothesCategory) {
                        Clothes clothes = (Clothes) selectedProduct;
                        clothes.setCategory((Clothes.ClothesCategory) selectedCategory);
                    } else if (selectedProduct instanceof Electronics && selectedCategory instanceof Electronics.ElectronicsCategory) {
                        Electronics electronics = (Electronics) selectedProduct;
                        electronics.setCategory((Electronics.ElectronicsCategory) selectedCategory);
                    }
                }

                loadProductsToTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    /**
     * Deletes the selected product from the inventory.
     *
     * @param e the action event
     */
    private void deleteProduct(ActionEvent e) {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(frame, "Please select a product to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Optional.ofNullable(products.get(selectedRow))
                .ifPresent(product -> {
                    products.remove(selectedRow);
                    loadProductsToTable();
                });
    }

    /**
     * Retrieves the button panel from the frame.
     *
     * @return the button panel, or null if not found
     */
    private JPanel getButtonPanel() {
        for (Component component : frame.getContentPane().getComponents()) {
            if (component instanceof JPanel) {
                return (JPanel) component;
            }
        }
        return null;
    }

    /**
     * Searches for products matching the entered search term.
     *
     * @param e the action event
     */
    private void searchProduct(ActionEvent e) {
        String searchTerm = JOptionPane.showInputDialog(frame, "Enter a search term:");
        if (searchTerm == null || searchTerm.isEmpty()) return;

        searchModel = new DefaultTableModel(new Object[]{"Name", "Price", "Quantity", "Category"}, 0);
        products.stream()
                .filter(product -> product.getName().toLowerCase().contains(searchTerm.toLowerCase()))
                .forEach(product -> searchModel.addRow(new Object[]{product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()}));

        productTable.setModel(searchModel);

        JPanel buttonPanel = getButtonPanel();
        if (buttonPanel != null) {
            buttonPanel.getComponent(7).setVisible(true);
        }
    }

    /**
     * Displays sorting options for the user to choose.
     *
     * @param e the action event
     */
    private void showSortOptions(ActionEvent e) {
        String[] options = {"Sort by Name", "Sort by Price", "Sort by Quantity", "Sort by Category"};
        JComboBox<String> sortOptions = new JComboBox<>(options);

        int choice = JOptionPane.showConfirmDialog(frame, sortOptions, "Select Sort Option",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

        if (choice == JOptionPane.OK_OPTION) {
            String selectedOption = (String) sortOptions.getSelectedItem();

            switch (selectedOption) {
                case "Sort by Name":
                    sortProductsByName();
                    break;
                case "Sort by Price":
                    sortProductsByPrice();
                    break;
                case "Sort by Quantity":
                    sortProductsByQuantity();
                    break;
                case "Sort by Category":
                    sortProductsByCategory();
                    break;
            }
        }
    }

    /**
     * Sorts the products by name.
     */
    private void sortProductsByName() {
        products.sort(Comparator.comparing(Product::getName));
        loadProductsToTable();
    }

    /**
     * Sorts the products by price.
     */
    private void sortProductsByPrice() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
        loadProductsToTable();
    }

    /**
     * Sorts the products by quantity.
     */
    private void sortProductsByQuantity() {
        products.sort(Comparator.comparingInt(Product::getQuantity));
        loadProductsToTable();
    }

    /**
     * Sorts the products by category.
     */
    private void sortProductsByCategory() {
        products.sort(Comparator.comparing(Product::getCategory));
        loadProductsToTable();
    }


    /**
     * Saves the current products to a file.
     *
     * @param e the action event
     */
    private void saveProductsToFile(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        int choice = fileChooser.showSaveDialog(frame);
        if (choice == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (Product product : products) {
                    String productType = "";
                    if (product instanceof Food) {
                        productType = "Food";
                    } else if (product instanceof Clothes) {
                        productType = "Clothes";
                    } else if (product instanceof Electronics) {
                        productType = "Electronics";
                    }

                    writer.write(productType + "," + product.getName() + "," + product.getPrice() + "," + product.getQuantity() + "," + product.getCategory());
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(frame, "Products saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Failed to save products.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Loads products from a file.
     *
     * @param e the action event
     */
    private void loadProductsFromFile(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        int choice = fileChooser.showOpenDialog(frame);
        if (choice == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                products.clear();
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    String type = parts[0];
                    String name = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    int quantity = Integer.parseInt(parts[3]);
                    String category = parts[4];

                    Product product = null;
                    if (type.equals("Food")) {
                        product = new Food(name, price, quantity, Food.FoodCategory.valueOf(category));
                    } else if (type.equals("Clothes")) {
                        product = new Clothes(name, price, quantity, Clothes.ClothesCategory.valueOf(category));
                    } else if (type.equals("Electronics")) {
                        product = new Electronics(name, price, quantity, Electronics.ElectronicsCategory.valueOf(category));
                    }

                    if (product != null) {
                        products.add(product);
                    }
                }
                loadProductsToTable();
            } catch (IOException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, "Failed to load products. Please check the file format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Loads the products into the table model.
     * VAT is calculated and added to the price
     */
    private void loadProductsToTable() {
        tableModel.setRowCount(0);
        products.stream()
                .map(product -> new Object[]{
                        product.getName(),
                        String.format("%.2f", product.calculateVAT()),
                        product.getQuantity(),
                        product.getCategory()
                })
                .forEach(tableModel::addRow);
    }
}
