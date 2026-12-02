package org.example.model;

import java.util.ArrayList;

public class Order {

    private ArrayList<Product> products;

    public Order() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public double calculateTotal() {

        double total = 0;

        for (Product product : products) {
            total += product.calculatePrice();
        }

        return total;
    }

    public boolean hasFoodItem() {

        for (Product product : products) {

            if (product instanceof DungeonSoup) {
                return true;
            }
        }

        return false;
    }
}
