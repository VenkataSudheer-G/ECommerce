package com.ecommerce.ui;

import com.ecommerce.model.Cart;
import com.ecommerce.model.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Single product UI card.
 */
public class ProductPanel extends JPanel {
    public ProductPanel(Product product, Cart cart) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel name = new JLabel(product.getName());
        name.setFont(name.getFont().deriveFont(Font.BOLD, 14f));
        JLabel price = new JLabel("Price: ₹" + String.format("%.2f", product.getPrice()));
        JTextArea desc = new JTextArea(product.getDescription());
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setBackground(getBackground());
        JPanel top = new JPanel(new BorderLayout());
        top.add(name, BorderLayout.NORTH);
        top.add(price, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(desc, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JSpinner qty = new JSpinner(new SpinnerNumberModel(1, 1, product.getStock(), 1));
        JButton addBtn = new JButton("Add to Cart");
        addBtn.addActionListener((ActionEvent e) -> {
            int q = (int) qty.getValue();
            cart.addProduct(product, q);
            // notify main UI to refresh — using event bus would be nicer, but we'll use SwingUtilities.invokeLater and letting MainFrame poll or call refresh
            SwingUtilities.getWindowAncestor(this).repaint();
            // Inform user
            JOptionPane.showMessageDialog(this, q + " x " + product.getName() + " added to cart.");
        });
        bottom.add(new JLabel("Qty:"));
        bottom.add(qty);
        bottom.add(addBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
