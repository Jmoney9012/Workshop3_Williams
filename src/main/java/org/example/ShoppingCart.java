package org.example;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public List<Product> cart = new ArrayList<>();

    public void addToCart(Product product){
        cart.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    public void removeFromCart(Product product){
        cart.remove(product);
        System.out.println(product.getName() + " removed from cart.");
    }

    public double getCartTotal(){
        double total = 0;
        for(Product p : cart){
            total += p.getPrice();
        }
        return total;
    }
}
