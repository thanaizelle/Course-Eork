package org.example.service;

import org.example.model.Product;
import java.util.*;

public class ShopService {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void showProducts() {
        products.forEach(p -> System.out.println(p.getInfo()));
    }

    public Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}