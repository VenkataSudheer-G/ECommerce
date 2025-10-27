package com.ecommerce;

import com.ecommerce.model.Cart;
import com.ecommerce.model.ProductCatalog;
import com.ecommerce.ui.MainFrame;

import javax.swing.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProductCatalog catalog = new ProductCatalog();
            try {
                catalog.loadFromCsv("products.csv");
            } catch (IOException e) {
                System.err.println("Failed to load products.csv: " + e.getMessage());
            }
            Cart cart = new Cart();
            MainFrame.createAndShow(catalog, cart);
        });
    }
}
