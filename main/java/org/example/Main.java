package org.example;

import org.example.model.*;
import org.example.service.*;
import org.example.util.InputUtil;

public class Main {
    public static void main(String[] args) {

        ShopService shop = new ShopService();
        CartService cart = new CartService();

        shop.addProduct(new Electronics(1, "Phone", 500, 12));
        shop.addProduct(new Electronics(10, "Ipad", 1500, 13 ));
        shop.addProduct(new Clothing(2, "T-shirt", 20, "M"));
        shop.addProduct(new Clothing(3, "Dress", 100, "L"));

        while (true) {
            System.out.println("1. Show products");
            System.out.println("2. Add to cart");
            System.out.println("3. Show cart");
            System.out.println("4. Exit");

            int choice = InputUtil.getInt();

            switch (choice) {
                case 1 -> shop.showProducts();

                case 2 -> {
                    System.out.println("Enter ID:");
                    int id = InputUtil.getInt();
                    var p = shop.findById(id);
                    if (p != null) cart.add(p);
                }

                case 3 -> cart.showCart();

                case 4 -> {
                    System.out.println("Bye!");
                    return;
                }
            }
        }
    }
}