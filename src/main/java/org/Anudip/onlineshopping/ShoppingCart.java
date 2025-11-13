package org.Anudip.onlineshopping;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
	
	private Map<Product, Integer> cart = new HashMap<>();

    // Add product to cart
    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0!");
            return;
        }
        cart.put(product, cart.getOrDefault(product, 0) + quantity);
        System.out.println(quantity + " " + product.getName() + "(s) added to the cart.");
    }

    // Remove product from cart
    public void removeProduct(Product product) {
        if (cart.containsKey(product)) {
            cart.remove(product);
            System.out.println(product.getName() + " removed from the cart.");
        } else {
            System.out.println("Product not found in cart!");
        }
    }

    // Update quantity of product
    public void updateQuantity(Product product, int newQuantity) {
        if (!cart.containsKey(product)) {
            System.out.println("Product not found in cart!");
            return;
        }
        if (newQuantity <= 0) {
            removeProduct(product);
        } else {
            cart.put(product, newQuantity);
            System.out.println("Updated " + product.getName() + " quantity to " + newQuantity);
        }
    }

    // Display all products in cart
    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("🛒 Your cart is empty!");
            return;
        }
        System.out.println("\n------ CART DETAILS ------");
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            System.out.printf("%-20s  Qty: %-5d  Price: ₹%.2f  Subtotal: ₹%.2f%n",
                    p.getName(), qty, p.getPrice(), p.getPrice() * qty);
        }
    }

    // Calculate total and apply discount
    public void calculateBill() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        double total = 0;
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }

        double discount = 0;
        if (total > 5000)
            discount = total * 0.15; // 15% discount
        else if (total > 2000)
            discount = total * 0.10; // 10% discount
        else if (total > 1000)
            discount = total * 0.05; // 5% discount

        double finalAmount = total - discount;
        System.out.println("\n------ BILL SUMMARY ------");
        System.out.printf("Total Amount: ₹%.2f%n", total);
        System.out.printf("Discount: ₹%.2f%n", discount);
        System.out.printf("Final Payable: ₹%.2f%n", finalAmount);
    }

}
