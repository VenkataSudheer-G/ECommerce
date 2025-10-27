package com.ecommerce.ui;

import com.ecommerce.model.Cart;
import com.ecommerce.model.CartItem;
import com.ecommerce.util.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Simple checkout: asks user name & address, writes order to orders.txt
 */
public class CheckoutDialog extends JDialog {
    public CheckoutDialog(Window owner, Cart cart) {
        super(owner, "Checkout", ModalityType.APPLICATION_MODAL);
        setSize(400, 300);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(4,1,5,5));
        JTextField name = new JTextField();
        JTextArea address = new JTextArea(3, 20);
        address.setLineWrap(true);
        form.add(new JLabel("Full Name:"));
        form.add(name);
        form.add(new JLabel("Address:"));
        form.add(new JScrollPane(address));
        add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton confirm = new JButton("Confirm Order");
        confirm.addActionListener(e -> {
            if (name.getText().trim().isEmpty() || address.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name and address.");
                return;
            }
            // write simple order summary
            StringBuilder sb = new StringBuilder();
            sb.append("ORDER|").append(LocalDateTime.now()).append("|").append(name.getText().trim()).append("|");
            sb.append(address.getText().trim()).append("|TOTAL:").append(String.format("%.2f", cart.getTotal())).append("|ITEMS:");
            for (CartItem item : cart.getItems()) {
                sb.append(item.getProduct().getId()).append("x").append(item.getQuantity()).append(";");
            }
            try {
                FileUtil.appendLine("orders.txt", sb.toString());
                JOptionPane.showMessageDialog(this, "Order placed! Saved to orders.txt");
                cart.clear();
                dispose();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to save order: " + ex.getMessage());
            }
        });

        bottom.add(confirm);
        add(bottom, BorderLayout.SOUTH);
    }
}
