package com.ecommerce.ui;

import com.ecommerce.model.Cart;
import com.ecommerce.model.Product;
import com.ecommerce.model.ProductCatalog;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window.
 */
public class MainFrame extends JFrame {
    private final ProductCatalog catalog;
    private final Cart cart;
    private final JPanel productsContainer = new JPanel();
    private final CartPanel cartPanel;

    public MainFrame(ProductCatalog catalog, Cart cart) {
        super("ECommerceSwing");
        this.catalog = catalog;
        this.cart = cart;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout());

        productsContainer.setLayout(new GridLayout(0, 2, 8, 8));
        JScrollPane leftScroll = new JScrollPane(productsContainer);
        leftScroll.setBorder(BorderFactory.createTitledBorder("Products"));

        cartPanel = new CartPanel(cart);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftScroll, cartPanel);
        split.setDividerLocation(600);

        add(split, BorderLayout.CENTER);

        loadProductsIntoUI();
    }

    private void loadProductsIntoUI() {
        productsContainer.removeAll();
        for (Product p : catalog.getProducts()) {
            ProductPanel card = new ProductPanel(p, cart);
            productsContainer.add(card);
        }
        productsContainer.revalidate();
        productsContainer.repaint();
        // Periodically update cart panel from product panels' add actions — we will use a small timer to refresh cart
        Timer t = new Timer(500, e -> cartPanel.refresh());
        t.start();
    }

    public static MainFrame createAndShow(ProductCatalog catalog, Cart cart) {
        MainFrame mf = new MainFrame(catalog, cart);
        mf.setLocationRelativeTo(null);
        mf.setVisible(true);
        return mf;
    }
}
