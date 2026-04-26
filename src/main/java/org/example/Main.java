package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner jw = new Scanner(System.in);
        List<Product> inventory = FileManager.getProducts();
        ShoppingCart shoppingCart = new ShoppingCart();

        while(true){
            showMenu();
            System.out.print("Choose an option: ");
            String homeOption = jw.nextLine().trim();

            switch(homeOption){
                case "1":
                    boolean productMenuOpen = true;

                    while(productMenuOpen){
                        System.out.println("\n===========================");
                        System.out.println("       Product Menu         ");
                        System.out.println("===========================");
                        System.out.println("1. View every product");
                        System.out.println("2. Look up product by name");
                        System.out.println("3. Search by price range");
                        System.out.println("4. Browse by department");
                        System.out.println("5. Add item to cart");
                        System.out.println("6. Return home");
                        System.out.print("Select an option: ");

                        String productOption = jw.nextLine().trim();

                        if(productOption.equals("1")){
                            showAllProducts(inventory);
                        }
                        else if(productOption.equals("2")){
                            System.out.print("Enter the product name to search: ");
                            String nameSearch = jw.nextLine().trim();
                            searchProductsByName(inventory, nameSearch);
                        }
                        else if(productOption.equals("3")){
                            System.out.print("Enter the lowest price: ");
                            double minPrice = jw.nextDouble();

                            System.out.print("Enter the highest price: ");
                            double maxPrice = jw.nextDouble();
                            jw.nextLine();

                            searchProductsByPriceRange(inventory, minPrice, maxPrice);
                        }
                        else if(productOption.equals("4")){
                            System.out.print("Enter the department name: ");
                            String departmentSearch = jw.nextLine().trim();
                            searchProductsByCategory(inventory, departmentSearch);
                        }
                        else if(productOption.equals("5")){
                            System.out.print("Enter the SKU of the product to add: ");
                            String skuSearch = jw.nextLine().trim();

                            Product selectedProduct = selectProductBySku(inventory, skuSearch);

                            if(selectedProduct != null){
                                shoppingCart.addToCart(selectedProduct);
                            }
                            else{
                                System.out.println("No product matched that SKU.");
                            }
                        }
                        else if(productOption.equals("6")){
                            productMenuOpen = false;
                        }
                        else{
                            System.out.println("That choice is not available.");
                        }
                    }
                    break;

                case "2":
                    boolean cartMenuOpen = true;

                    while(cartMenuOpen){
                        System.out.println("\n===========================");
                        System.out.println("       Shopping Cart        ");
                        System.out.println("===========================");

                        if(shoppingCart.cart.isEmpty()){
                            System.out.println("There are currently no items in your cart.");
                        }
                        else{
                            checkDuplicates(shoppingCart);
                            System.out.printf("Cart total: $%.2f%n", shoppingCart.getCartTotal());
                        }

                        System.out.println("\n1. Remove an item");
                        System.out.println("2. Complete purchase");
                        System.out.println("3. Return home");
                        System.out.print("Select an option: ");

                        String cartOption = jw.nextLine().trim();

                        if(cartOption.equals("1")){
                            if(shoppingCart.cart.isEmpty()){
                                System.out.println("You cannot remove anything because the cart is empty.");
                            }
                            else{
                                System.out.print("Enter the SKU of the item to remove: ");
                                String removeSku = jw.nextLine().trim();

                                Product productToRemove = selectProductBySku(shoppingCart.cart, removeSku);

                                if(productToRemove != null){
                                    shoppingCart.removeFromCart(productToRemove);
                                }
                                else{
                                    System.out.println("That SKU was not found in your cart.");
                                }
                            }
                        }
                        else if(cartOption.equals("2")){
                            if(shoppingCart.cart.isEmpty()){
                                System.out.println("Checkout is unavailable because the cart is empty.");
                            }
                            else{
                                System.out.printf("Purchase complete. Your total was $%.2f.%n",
                                        shoppingCart.getCartTotal());
                                shoppingCart.cart.clear();
                                cartMenuOpen = false;
                            }
                        }
                        else if(cartOption.equals("3")){
                            cartMenuOpen = false;
                        }
                        else{
                            System.out.println("Please choose one of the listed cart options.");
                        }
                    }
                    break;

                case "3":
                    System.out.println("Program closed. Have a good day!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Please enter 1, 2, or 3.");
                    break;
            }
        }
    }

    public static void showMenu(){
        System.out.println("\n===========================");
        System.out.println("       Home Menu            ");
        System.out.println("===========================");
        System.out.println("1. Product options");
        System.out.println("2. Cart options");
        System.out.println("3. Quit program");
    }

    public static void showAllProducts(List<Product> products){
        System.out.println("\n--- Product List ---");

        for(Product item : products){
            System.out.println(item);
        }
    }

    public static Product selectProductBySku(List<Product> products, String sku){
        for(Product item : products){
            if(item.getSku().equalsIgnoreCase(sku)){
                System.out.println("Matching product:");
                System.out.println(item);
                return item;
            }
        }

        return null;
    }

    public static void searchProductsByName(List<Product> products, String name){
        String searchName = name.toLowerCase();
        boolean foundMatch = false;

        products.sort(Comparator.comparing(Product::getName));

        for(Product item : products){
            if(item.getName().toLowerCase().contains(searchName)){
                System.out.println(item);
                foundMatch = true;
            }
        }

        if(!foundMatch){
            System.out.println("No products matched that name.");
        }
    }

    public static void searchProductsByPriceRange(List<Product> products, double min, double max){
        if(min > max){
            System.out.println("The minimum price cannot be higher than the maximum price.");
            return;
        }

        boolean foundMatch = false;

        products.sort(Comparator.comparing(Product::getPrice));

        for(Product item : products){
            if(item.getPrice() >= min && item.getPrice() <= max){
                System.out.println(item);
                foundMatch = true;
            }
        }

        if(!foundMatch){
            System.out.println("No products were found within that price range.");
        }
    }

    public static void searchProductsByCategory(List<Product> products, String category){
        String searchCategory = category.toLowerCase();
        boolean foundMatch = false;

        products.sort(Comparator.comparing(Product::getDepartment));

        for(Product item : products){
            if(item.getDepartment().toLowerCase().contains(searchCategory)){
                System.out.println(item);
                foundMatch = true;
            }
        }

        if(!foundMatch){
            System.out.println("No products were found in that department.");
        }
    }

    public static void checkDuplicates(ShoppingCart shoppingCart){
        List<String> printedSkus = new ArrayList<>();

        for(Product item : shoppingCart.cart){
            String sku = item.getSku();

            if(printedSkus.contains(sku)){
                continue;
            }

            int amount = 0;

            for(Product cartItem : shoppingCart.cart){
                if(cartItem.getSku().equals(sku)){
                    amount++;
                }
            }

            System.out.printf("%s %s x%d $%.2f%n",
                    item.getSku(),
                    item.getName(),
                    amount,
                    item.getPrice() * amount);

            printedSkus.add(sku);
        }
    }
}
