package com.klu.loader;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.product;

public class productDataLoader {

    public static void loadProducts(Session session) {

        Transaction tx = session.beginTransaction();

        session.persist(new product("Laptop", 900.0, 10, "Electronics"));
        session.persist(new product("Mouse", 25.0, 50, "Electronics"));
        session.persist(new product("Keyboard", 45.0, 30, "Electronics"));
        session.persist(new product("Monitor", 300.0, 20, "Electronics"));
        session.persist(new product("Desk Chair", 150.0, 5, "Furniture"));
        session.persist(new product("Desk Lamp", 35.0, 25, "Furniture"));
        session.persist(new product("Notebook", 6.0, 100, "Stationery"));
        session.persist(new product("Pen Set", 12.0, 75, "Stationery"));

        tx.commit();

        System.out.println("Sample Products Inserted Successfully");
    }
}