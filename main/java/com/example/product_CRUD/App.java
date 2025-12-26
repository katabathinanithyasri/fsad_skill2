package com.example.product_CRUD;

import java.util.List;

public class App {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT UNIQUE PRODUCTS
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setDescription("Dell Inspiron");
        p1.setPrice(55000);
        p1.setQuantity(10);

        Product p2 = new Product();
        p2.setName("Keyboard");
        p2.setDescription("Mechanical");
        p2.setPrice(2500);
        p2.setQuantity(20);

        Product p3 = new Product();
        p3.setName("Mouse");
        p3.setDescription("Wireless");
        p3.setPrice(1200);
        p3.setQuantity(30);

        Product p4 = new Product();
        p4.setName("Monitor");
        p4.setDescription("LED 24\"");
        p4.setPrice(15000);
        p4.setQuantity(12);

        Product p5 = new Product();
        p5.setName("Printer");
        p5.setDescription("HP Laser");
        p5.setPrice(18000);
        p5.setQuantity(5);

        // Save products
        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);
        dao.saveProduct(p5);

        // READ ALL PRODUCTS
        System.out.println("---- ALL PRODUCTS ----");
        List<Product> list = dao.getAllProducts();
        for (Product p : list) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getDescription() + " " +
                    p.getPrice() + " " +
                    p.getQuantity()
            );
        }

        // READ PRODUCT BY ID
        System.out.println("\n---- PRODUCT WITH ID 1 ----");
        Product product = dao.getProductById(1);
        if (product != null) {
            System.out.println(
                    product.getId() + " " +
                    product.getName() + " " +
                    product.getPrice()
            );
        }

        // UPDATE PRODUCT ID 1
        dao.updateProduct(1, 52000, 8);

        // DELETE PRODUCT ID 2
        dao.deleteProduct(2);

        System.out.println("\nOperation completed");
    }
}
