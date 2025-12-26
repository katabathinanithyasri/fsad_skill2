package com.example.product_CRUD;

import java.net.URL;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            // Load hibernate.cfg.xml from src/main/java
            ClassLoader classLoader = HibernateUtil.class.getClassLoader();
            URL cfgUrl = classLoader.getResource("Hibernate.cfg.xml");

            if (cfgUrl == null) {
                throw new RuntimeException("Hibernate.cfg.xml NOT FOUND in src/main/java");
            }

            StandardServiceRegistry ssr =
                    new StandardServiceRegistryBuilder()
                            .configure(cfgUrl)
                            .build();

            Metadata metadata =
                    new MetadataSources(ssr)
                            .getMetadataBuilder()
                            .build();

            sessionFactory =
                    metadata.getSessionFactoryBuilder().build();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
