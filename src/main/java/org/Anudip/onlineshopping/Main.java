package org.Anudip.onlineshopping;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        // Sample Products
        Product p1 = new Product(101, "Laptop", 55000);
        Product p2 = new Product(102, "Headphones", 1500);
        Product p3 = new Product(103, "Keyboard", 800);
        Product p4 = new Product(104, "Mouse", 600);

        while (true) {
            System.out.println("\n========= ONLINE SHOPPING CART =========");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. View Cart");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Products:");
                    System.out.println("1. Laptop (₹55000)");
                    System.out.println("2. Headphones (₹1500)");
                    System.out.println("3. Keyboard (₹800)");
                    System.out.println("4. Mouse (₹600)");
                    System.out.print("Enter Product ID (1-4): ");
                    int pid = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    switch (pid) {
                        case 1-> cart.addProduct(p1, qty);
                        case 2 -> cart.addProduct(p2, qty);
                        case 3 -> cart.addProduct(p3, qty);
                        case 4 -> cart.addProduct(p4, qty);
                        default -> System.out.println("Invalid product ID!");
                    }
            
            break;

                case 2:
                    System.out.print("Enter Product ID to remove: ");
                    int rid = sc.nextInt();
                    switch (rid) {
                        case 1 -> cart.removeProduct(p1);
                        case 2 -> cart.removeProduct(p2);
                        case 3 -> cart.removeProduct(p3);
                        case 4 -> cart.removeProduct(p4);
                        default -> System.out.println("Invalid product ID!");
                    }
        
            break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter new quantity: ");
                    int newQty = sc.nextInt();
                    switch (uid) {
                        case 1 -> cart.updateQuantity(p1, newQty);
                        case 2 -> cart.updateQuantity(p2, newQty);
                        case 3 -> cart.updateQuantity(p3, newQty);
                        case 4 -> cart.updateQuantity(p4, newQty);
                        default -> System.out.println("Invalid product ID!");
                    }
            }
	
                switch(choice) {
               case 4 -> cart.viewCart();
                case 5 -> cart.calculateBill();
                case 6 -> {
                    System.out.println("Thank you for shopping! ");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
	}
	}

        

        
	
