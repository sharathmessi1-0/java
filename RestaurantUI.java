import javax.swing.*;
import java.awt.event.*;

public class RestaurantUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("🍽 Restaurant Ordering System");

        // Labels
        JLabel nameLabel = new JLabel("Item Name:");
        nameLabel.setBounds(20, 20, 100, 30);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(20, 60, 100, 30);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(20, 100, 100, 30);

        // Text fields
        JTextField nameField = new JTextField();
        nameField.setBounds(120, 20, 150, 30);

        JTextField priceField = new JTextField();
        priceField.setBounds(120, 60, 150, 30);

        JTextField qtyField = new JTextField();
        qtyField.setBounds(120, 100, 150, 30);

        // Buttons
        JButton addBtn = new JButton("Add Item");
        addBtn.setBounds(20, 150, 120, 30);

        JButton viewBtn = new JButton("View Menu");
        viewBtn.setBounds(150, 150, 120, 30);

        JButton orderBtn = new JButton("Place Order");
        orderBtn.setBounds(80, 190, 150, 30);

        // Output
        JTextArea output = new JTextArea();
        output.setBounds(20, 240, 250, 100);

        // Add to frame
        frame.add(nameLabel);
        frame.add(priceLabel);
        frame.add(qtyLabel);
        frame.add(nameField);
        frame.add(priceField);
        frame.add(qtyField);
        frame.add(addBtn);
        frame.add(viewBtn);
        frame.add(orderBtn);
        frame.add(output);

        frame.setSize(320, 400);
        frame.setLayout(null);
        frame.setVisible(true);

        // Objects
        MenuDAO menuDAO = new MenuDAO();
        OrderDAO orderDAO = new OrderDAO();

        // Button Actions
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());

                menuDAO.addItem(name, price);
                output.setText("✅ Item Added!");

            } catch (Exception ex) {
                output.setText("❌ Invalid Input!");
            }
        });

        viewBtn.addActionListener(e -> {
            menuDAO.viewMenu();
            output.setText("📋 Menu printed in console");
        });

        orderBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int qty = Integer.parseInt(qtyField.getText());

                orderDAO.placeOrder(name, qty, price);
                output.setText("✅ Order Placed!");

            } catch (Exception ex) {
                output.setText("❌ Invalid Input!");
            }
        });
    }
}