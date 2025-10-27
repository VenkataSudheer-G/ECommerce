package com.ecommerce.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addProduct(Product p, int qty) {
        Optional<CartItem> existing = items.stream().filter(i -> i.getProduct().getId().equals(p.getId())).findFirst();
        if (existing.isPresent()) {
            CartItem it = existing.get();
            it.setQuantity(it.getQuantity() + qty);
        } else {
            items.add(new CartItem(p, qty));
        }
    }

    public void removeProduct(String productId) {
        items.removeIf(i -> i.getProduct().getId().equals(productId));
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getTotal).sum();
    }

    public void clear() {
        items.clear();
    }
}
