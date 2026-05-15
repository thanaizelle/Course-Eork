package org.example.service;

import org.example.model.Product;
import java.util.*;

public class CartService {
    private List<Product> cart = new ArrayList<>();

    public void add(Product p) {
        cart.add(p);
    }

    public void showCart() {
        cart.forEach(p -> System.out.println(p.getInfo()));
    }

    public double total() {
        return cart.stream().mapToDouble(Product::getPrice).sum();
    }
}
