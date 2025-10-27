package com.ecommerce.model;

import com.ecommerce.util.FileUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Load products from CSV: id,name,description,price,stock
 */
public class ProductCatalog {
    private final List<Product> products = new ArrayList<>();

    public ProductCatalog() {}

    public void loadFromCsv(String path) throws IOException {
        List<String> lines = FileUtil.readAllLines(path);
        products.clear();
        for (String line : lines) {
            if (line.trim().isEmpty() || line.startsWith("#")) continue;
            String[] parts = line.split(",");
            if (parts.length < 5) continue;
            String id = parts[0].trim();
            String name = parts[1].trim();
            String desc = parts[2].trim();
            double price = Double.parseDouble(parts[3].trim());
            int stock = Integer.parseInt(parts[4].trim());
            products.add(new Product(id, name, desc, price, stock));
        }
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }

    public Product getById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
}
