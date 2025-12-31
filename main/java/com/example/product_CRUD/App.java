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

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);
        dao.saveProduct(p5);

        // READ ALL PRODUCTS
        System.out.println("\n---- ALL PRODUCTS ----");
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

        // TASK 3: SORT BY PRICE
        System.out.println("\n---- PRICE ASCENDING ----");
        for (Product p : dao.getProductsByPriceAsc()) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        System.out.println("\n---- PRICE DESCENDING ----");
        for (Product p : dao.getProductsByPriceDesc()) {
            System.out.println(p.getName() + " " + p.getPrice());
        }

        // TASK 5: PAGINATION
        System.out.println("\n---- FIRST 3 PRODUCTS ----");
        for (Product p : dao.getProductsWithPagination(0, 3)) {
            System.out.println(p.getName());
        }

        System.out.println("\n---- NEXT 3 PRODUCTS ----");
        for (Product p : dao.getProductsWithPagination(3, 3)) {
            System.out.println(p.getName());
        }

        // TASK 6: AGGREGATE FUNCTIONS
        System.out.println("\nTotal products: " + dao.countTotalProducts());
        System.out.println("Products with quantity > 0: " + dao.countProductsWithQuantity());

        System.out.println("\n---- GROUP BY DESCRIPTION ----");
        for (Object[] obj : dao.countProductsGroupedByDescription()) {
            System.out.println(obj[0] + " : " + obj[1]);
        }

        Object[] minMax = dao.getMinAndMaxPrice();
        System.out.println("\nMinimum Price: " + minMax[0]);
        System.out.println("Maximum Price: " + minMax[1]);

        System.out.println("\nOperation completed");
    }
}
