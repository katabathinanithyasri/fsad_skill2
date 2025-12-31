package com.example.product_CRUD;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(p);

        tx.commit();
        session.close();
    }

    // READ BY ID
    public Product getProductById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product p = session.get(Product.class, id);
        session.close();
        return p;
    }

    // READ ALL
    public List<Product> getAllProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list =
                session.createQuery("from Product", Product.class).list();

        session.close();
        return list;
    }

    // UPDATE
    public void updateProduct(int id, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);
        if (p != null) {
            p.setPrice(price);
            p.setQuantity(quantity);
            session.update(p);
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);
        if (p != null) {
            session.delete(p);
        }

        tx.commit();
        session.close();
    }

    // TASK 3a: SORT BY PRICE ASC
    public List<Product> getProductsByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list =
                session.createQuery(
                        "from Product p order by p.price asc",
                        Product.class
                ).list();

        session.close();
        return list;
    }

    // TASK 3b: SORT BY PRICE DESC
    public List<Product> getProductsByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list =
                session.createQuery(
                        "from Product p order by p.price desc",
                        Product.class
                ).list();

        session.close();
        return list;
    }

    // TASK 5: PAGINATION
    public List<Product> getProductsWithPagination(int start, int size) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list =
                session.createQuery("from Product", Product.class)
                        .setFirstResult(start)
                        .setMaxResults(size)
                        .list();

        session.close();
        return list;
    }

    // TASK 6a: COUNT TOTAL PRODUCTS
    public long countTotalProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        long count =
                session.createQuery(
                        "select count(p) from Product p",
                        Long.class
                ).uniqueResult();

        session.close();
        return count;
    }

    // TASK 6b: COUNT PRODUCTS WHERE QUANTITY > 0
    public long countProductsWithQuantity() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        long count =
                session.createQuery(
                        "select count(p) from Product p where p.quantity > 0",
                        Long.class
                ).uniqueResult();

        session.close();
        return count;
    }

    // TASK 6c: COUNT PRODUCTS GROUPED BY DESCRIPTION
    public List<Object[]> countProductsGroupedByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Object[]> list =
                session.createQuery(
                        "select p.description, count(p) from Product p group by p.description"
                ).list();

        session.close();
        return list;
    }

    // TASK 6d: MIN AND MAX PRICE
    public Object[] getMinAndMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Object[] result =
                session.createQuery(
                        "select min(p.price), max(p.price) from Product p",
                        Object[].class
                ).uniqueResult();

        session.close();
        return result;
    }
}
