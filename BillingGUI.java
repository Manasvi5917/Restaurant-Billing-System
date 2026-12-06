import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BillingGUI extends JFrame {
private JTextField customerNameField;
private JTextField customerPhoneField;
private JComboBox<String> paymentMethodComboBox;
private boolean couponApplied = false;
    private JComboBox<FoodItem> foodComboBox;
    private JComboBox<String> categoryComboBox;
    private JTextField quantityField;

    private JTable billTable;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel subtotalLabel;
    private JLabel gstLabel;
    private JLabel discountLabel;
    private RestaurantBilling billing;

    private ArrayList<FoodItem> foodMenu;

    public BillingGUI() {

        billing = new RestaurantBilling();

        foodMenu = new ArrayList<>();

        setTitle("Restaurant Billing System");
       setSize(1000, 750);
setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createFoodMenu();
        createGUI();

    }

  
private void createFoodMenu() {

    // Veg Items
    foodMenu.add(new FoodItem("Idli", 30, "Veg"));
    foodMenu.add(new FoodItem("Dosa", 50, "Veg"));
    foodMenu.add(new FoodItem("Poori", 40, "Veg"));
    foodMenu.add(new FoodItem("Veg Meals", 100, "Veg"));
    foodMenu.add(new FoodItem("Fried Rice", 80, "Veg"));

    // Non-Veg Items
    foodMenu.add(new FoodItem("Chicken Biryani", 150, "Non-Veg"));
    foodMenu.add(new FoodItem("Chicken Fried Rice", 130, "Non-Veg"));
    foodMenu.add(new FoodItem("Egg Rice", 90, "Non-Veg"));

    // Beverages
    foodMenu.add(new FoodItem("Coffee", 20, "Beverages"));
    foodMenu.add(new FoodItem("Tea", 15, "Beverages"));
    foodMenu.add(new FoodItem("Fresh Juice", 40, "Beverages"));

    // Desserts
    foodMenu.add(new FoodItem("Ice Cream", 50, "Desserts"));
    foodMenu.add(new FoodItem("Gulab Jamun", 40, "Desserts"));
    foodMenu.add(new FoodItem("Cake", 60, "Desserts"));
}

private void loadFoodItems(String category) {

    foodComboBox.removeAllItems();

    for (FoodItem item : foodMenu) {

        if (category.equals("All") ||
                item.getCategory().equals(category)) {

            foodComboBox.addItem(item);
        }
    }
}

    // GUI Design
    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "RESTAURANT BILLING SYSTEM",
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(40, 80, 120));

        add(heading, BorderLayout.NORTH);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));

        // Selection Panel
        JPanel selectionPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 15)
        );

        selectionPanel.setBorder(
                BorderFactory.createTitledBorder("Select Food Items")
        );

        
categoryComboBox = new JComboBox<>();

categoryComboBox.addItem("All");
categoryComboBox.addItem("Veg");
categoryComboBox.addItem("Non-Veg");
categoryComboBox.addItem("Beverages");
categoryComboBox.addItem("Desserts");

foodComboBox = new JComboBox<>();

loadFoodItems("All");
JTextField searchField = new JTextField(12);

JButton searchButton = new JButton("Search Food");

JButton showAllButton = new JButton("Show All");

categoryComboBox.addActionListener(e -> {
    String category = (String) categoryComboBox.getSelectedItem();
    loadFoodItems(category);
});

searchButton.addActionListener(e -> {

    String searchText = searchField.getText().trim().toLowerCase();

    foodComboBox.removeAllItems();

    for (FoodItem item : foodMenu) {

        if (item.getName().toLowerCase().contains(searchText)) {
            foodComboBox.addItem(item);
        }
    }

    if (foodComboBox.getItemCount() == 0) {
        JOptionPane.showMessageDialog(this, "Food item not found!");
    }
});
showAllButton.addActionListener(e -> {

    searchField.setText("");

    String category = (String) categoryComboBox.getSelectedItem();

    loadFoodItems(category);
});
        quantityField = new JTextField(5);

        JButton addButton = new JButton("Add Item");

      selectionPanel.add(new JLabel("Category:"));
selectionPanel.add(categoryComboBox);

selectionPanel.add(new JLabel("Food Item:"));
selectionPanel.add(foodComboBox);
selectionPanel.add(new JLabel("Search:"));
selectionPanel.add(searchField);

selectionPanel.add(searchButton);
selectionPanel.add(showAllButton);

        selectionPanel.add(new JLabel("Quantity:"));
        selectionPanel.add(quantityField);

        selectionPanel.add(addButton);

        mainPanel.add(selectionPanel, BorderLayout.NORTH);
      
        // Customer Details Panel
JPanel customerPanel = new JPanel(new GridLayout(3, 2, 10, 10));

customerPanel.setBorder(
        BorderFactory.createTitledBorder("Customer Details")
);

customerPanel.add(new JLabel("Customer Name:"));

customerNameField = new JTextField(15);
customerPanel.add(customerNameField);

customerPanel.add(new JLabel("Phone Number:"));

customerPhoneField = new JTextField(15);
customerPanel.add(customerPhoneField);
customerPanel.add(new JLabel("Payment Method:"));

paymentMethodComboBox = new JComboBox<>(
        new String[]{"Cash", "UPI", "Card"}
);

customerPanel.add(paymentMethodComboBox);
        // Bill Table
        String[] columns = {
            "Food Item",
            "Price",
            "Quantity",
            "Total"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        billTable = new JTable(tableModel);

        billTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(billTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Order Details")
        );

        mainPanel.add(scrollPane, BorderLayout.CENTER);
       

        // Bottom Panel
        JPanel bottomPanel = new JPanel(
        new GridLayout(2, 5, 10, 10)
);

        totalLabel = new JLabel("Grand Total: Rs. 0.00");
        subtotalLabel = new JLabel("Subtotal: Rs. 0.00");
        gstLabel = new JLabel("GST (5%): Rs. 0.00");
        discountLabel = new JLabel("Discount: Rs. 0.00");

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

       JButton removeButton = new JButton("Remove Item");
JButton updateButton = new JButton("Update Quantity");
JButton generateButton = new JButton("Generate Bill");

JButton clearButton = new JButton("Clear Bill");

bottomPanel.add(subtotalLabel);
bottomPanel.add(totalLabel);
bottomPanel.add(gstLabel);
bottomPanel.add(discountLabel);
JTextField couponField = new JTextField(10);
JButton applyCouponButton = new JButton("Apply Coupon");
applyCouponButton.addActionListener(e -> {

    String couponCode = couponField.getText().trim();

    if (couponCode.equalsIgnoreCase("SAVE10")) {

        couponApplied = true;

        JOptionPane.showMessageDialog(
                this,
                "Coupon applied successfully! 10% discount."
        );

        updateTable();

    } else {

        couponApplied = false;

        JOptionPane.showMessageDialog(
                this,
                "Invalid coupon code!"
        );

        updateTable();
    }
});
bottomPanel.add(couponField);
bottomPanel.add(applyCouponButton);

bottomPanel.add(removeButton);
bottomPanel.add(updateButton);
bottomPanel.add(generateButton);
bottomPanel.add(clearButton);
       JPanel footerPanel = new JPanel(new BorderLayout(5, 5));

footerPanel.add(customerPanel, BorderLayout.NORTH);

footerPanel.add(bottomPanel, BorderLayout.SOUTH);

mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Button Actions

        addButton.addActionListener(e -> addItem());

        generateButton.addActionListener(e -> generateBill());

        clearButton.addActionListener(e -> clearBill());
removeButton.addActionListener(e -> removeItem());
updateButton.addActionListener(e -> updateQuantity());
    }

    // Add Food Item
    private void addItem() {

        try {

            FoodItem selectedItem =
                    (FoodItem) foodComboBox.getSelectedItem();

            int quantity = Integer.parseInt(
                    quantityField.getText().trim()
            );

            if (selectedItem == null || quantity <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select a food item and enter a valid quantity."
                );
                return;
            }

            billing.addItem(selectedItem, quantity);

            updateTable();

            quantityField.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid quantity."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );

        }

    }

    // Update Bill Table
    private void updateTable() {

        tableModel.setRowCount(0);

        for (BillItem item : billing.getBillItems()) {

            Object[] row = {

                item.getFoodItem().getName(),

                String.format(
                        "Rs. %.2f",
                        item.getFoodItem().getPrice()
                ),

                item.getQuantity(),

                String.format(
                        "Rs. %.2f",
                        item.getTotal()
                )

            };

            tableModel.addRow(row);

        }
double subtotal = billing.calculateTotal();

double discountAmount = couponApplied ? subtotal * 0.10 : 0.0;

double taxableAmount = subtotal - discountAmount;

double gst = taxableAmount * 0.05;

double grandTotal = taxableAmount + gst;

subtotalLabel.setText(
        String.format(
                "Subtotal: Rs. %.2f",
                subtotal
        )
);
discountLabel.setText(
        String.format(
                "Discount: Rs. %.2f",
                discountAmount
        )
);
gstLabel.setText(
        String.format(
                "GST (5%%): Rs. %.2f",
                gst
        )
);

totalLabel.setText(
        String.format(
                "Grand Total: Rs. %.2f",
                grandTotal
        )
);
    }

    // Generate Final Bill
    private void generateBill() {

        if (billing.getBillItems().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please add food items first."
            );

            return;
        }
        String customerName = customerNameField.getText().trim();
String customerPhone = customerPhoneField.getText().trim();

if (customerName.isEmpty() || customerPhone.isEmpty()) {

    JOptionPane.showMessageDialog(
            this,
            "Please enter customer name and phone number."
    );

    return;
}

if (!customerPhone.matches("\\d{10}")) {

    JOptionPane.showMessageDialog(
            this,
            "Please enter a valid 10-digit phone number."
    );

    return;
}

        StringBuilder billText = new StringBuilder();

        billText.append("       RESTAURANT BILL\n");
LocalDateTime now = LocalDateTime.now();

DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

billText.append(
        "Date & Time: " + now.format(formatter) + "\n"
);

billText.append("--------------------------------\n");
        billText.append("--------------------------------\n");
        billText.append(
        "Customer Name: " + customerNameField.getText().trim() + "\n"
);

billText.append(
        "Phone Number: " + customerPhoneField.getText().trim() + "\n"
);
billText.append(
        "Payment Method: " + paymentMethodComboBox.getSelectedItem() + "\n"
);
billText.append("--------------------------------\n");

        billText.append(
                String.format(
                        "%-15s %5s %10s\n",
                        "Food Item",
                        "Qty",
                        "Amount"
                )
        );

        billText.append("--------------------------------\n");

        for (BillItem item : billing.getBillItems()) {

            billText.append(
                    String.format(
                            "%-15s %5d %10.2f\n",
                            item.getFoodItem().getName(),
                            item.getQuantity(),
                            item.getTotal()
                    )
            );

        }

        billText.append("--------------------------------\n");

double subtotal = billing.calculateTotal();

double discountAmount = couponApplied ? subtotal * 0.10 : 0.0;

double taxableAmount = subtotal - discountAmount;

double gst = taxableAmount * 0.05;

double grandTotal = taxableAmount + gst;

billText.append(
        String.format(
                "Subtotal: Rs. %.2f\n",
                subtotal
        )
);
billText.append(
        String.format(
                "Discount: Rs. %.2f\n",
                discountAmount
        )
);

billText.append(
        String.format(
                "GST (5%%): Rs. %.2f\n",
                gst
        )
);

billText.append(
        String.format(
                "Grand Total: Rs. %.2f\n",
                grandTotal
        )
);

        billText.append("--------------------------------\n");

        billText.append("       THANK YOU!\n");

        billText.append("       VISIT AGAIN!");

        JTextArea billArea = new JTextArea(billText.toString());

        billArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        billArea.setEditable(false);

        int choice = JOptionPane.showOptionDialog(
        this,
        new JScrollPane(billArea),
        "Final Bill",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null,
        new Object[]{"Print Bill", "Close"},
        "Close"
);

if (choice == 0) {

    try {

        billArea.print();

    } catch (java.awt.print.PrinterException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Unable to print bill: " + ex.getMessage()
        );
    }
}
    }

 // Update Selected Item Quantity
private void updateQuantity() {

    int selectedRow = billTable.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select an item to update."
        );

        return;
    }

    String input = JOptionPane.showInputDialog(
            this,
            "Enter new quantity:"
    );

    if (input == null) {
        return;
    }

    try {

        int newQuantity = Integer.parseInt(input.trim());

        if (newQuantity <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Quantity must be greater than zero."
            );

            return;
        }

        BillItem selectedItem =
                billing.getBillItems().get(selectedRow);

        FoodItem food = selectedItem.getFoodItem();

        billing.getBillItems().set(
                selectedRow,
                new BillItem(food, newQuantity)
        );

        updateTable();

        JOptionPane.showMessageDialog(
                this,
                "Quantity updated successfully!"
        );

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid number."
        );

    }
}

// Remove Selected Item
private void removeItem() {

    int selectedRow = billTable.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select an item to remove."
        );

        return;
    }

    billing.getBillItems().remove(selectedRow);

    updateTable();

    JOptionPane.showMessageDialog(
            this,
            "Item removed successfully!"
    );
}

   // Clear Bill
private void clearBill() {

    billing.clearBill();

    couponApplied = false;

    updateTable();

    quantityField.setText("");

    JOptionPane.showMessageDialog(
            this,
            "Bill cleared successfully!"
    );

}

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            BillingGUI gui = new BillingGUI();

            gui.setVisible(true);

        });

    }
}