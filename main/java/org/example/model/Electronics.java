package org.example.model;

public class Electronics extends Product {
    private int warranty;

    public Electronics(int id, String name, double price, int warranty) {
        super(id, name, price);
        this.warranty = warranty;
    }

    @Override
    public String getInfo() {
        return "Electronics: " + getName() + ", warranty: " + warranty;
    }
}
