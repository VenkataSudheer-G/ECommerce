package com.ecommerce.ui;

import com.ecommerce.model.Cart;
import com.ecommerce.model.CartItem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Right side cart panel.
 */
public class CartPanel extends JPanel {
    private final Cart cart;
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);
    private final JLabel totalLabel = new JLabel("Total: ₹0.00");

    public CartPanel(Cart cart) {
        this.cart = cart;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Cart"));
        list.setVisibleRowCount(8);
        add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.addActionListener((ActionEvent e) -> {
            int idx = list.getSelectedIndex();
            if (idx >= 0) {
                CartItem item = cart.getItems().get(idx);
                cart.removeProduct(item.getProduct().getId());
                refresh();
            }
        });

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.addActionListener((ActionEvent e) -> {
            if (cart.getItems().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cart is empty.");
                return;
            }
            CheckoutDialog dialog = new CheckoutDialog(SwingUtilities.getWindowAncestor(this), cart);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            refresh();
        });

        btns.add(removeBtn);
        btns.add(checkoutBtn);
        bottom.add(btns, BorderLayout.CENTER);
        bottom.add(totalLabel, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        model.clear();
        for (CartItem item : cart.getItems()) {
            model.addElement(item.getProduct().getName() + " x" + item.getQuantity() + " — ₹" + String.format("%.2f", item.getTotal()));
        }
        totalLabel.setText("Total: ₹" + String.format("%.2f", cart.getTotal()));
        revalidate();
        repaint();
    }
}
