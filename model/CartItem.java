package com.ecommerce.model;

public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int initialQty) {
        this.product = product;
        this.quantity = Math.max(1, initialQty);
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int q) { this.quantity = Math.max(1, q); }
    public double getTotal() { return product.getPrice() * quantity; }
}
