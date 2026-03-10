package com.klu.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;

import com.klu.entity.product;
import com.klu.util.HibernateUtil;
import com.klu.loader.productDataLoader;

public class HQL {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Load sample data
        productDataLoader.loadProducts(session);

        System.out.println("===== SORT BY PRICE ASC =====");
        String hql = "FROM product ORDER BY price ASC";
        List<product> products = session.createQuery(hql, product.class).list();

        for(product p : products){
            System.out.println(p);
        }

        System.out.println("\n===== SORT BY PRICE DESC =====");
        String hql2 = "FROM product ORDER BY price DESC";
        List<product> list2 = session.createQuery(hql2, product.class).list();

        for(product p : list2){
            System.out.println(p);
        }

        System.out.println("\n===== SORT BY QUANTITY DESC =====");
        String hql3 = "FROM product ORDER BY quantity DESC";
        List<product> list3 = session.createQuery(hql3, product.class).list();

        for(product p : list3){
            System.out.println(p);
        }

        System.out.println("\n===== PAGINATION (FIRST 3 PRODUCTS) =====");
        Query<product> q1 = session.createQuery("FROM product", product.class);
        q1.setFirstResult(0);
        q1.setMaxResults(3);

        List<product> page1 = q1.list();
        for(product p : page1){
            System.out.println(p);
        }

        System.out.println("\n===== PAGINATION (NEXT 3 PRODUCTS) =====");
        Query<product> q2 = session.createQuery("FROM product", product.class);
        q2.setFirstResult(3);
        q2.setMaxResults(3);

        List<product> page2 = q2.list();
        for(product p : page2){
            System.out.println(p);
        }

        System.out.println("\n===== COUNT PRODUCTS WHERE QUANTITY > 0 =====");
        String hql4 = "SELECT COUNT(*) FROM product WHERE quantity > 0";
        Long count = session.createQuery(hql4, Long.class).uniqueResult();
        System.out.println("Products with quantity > 0: " + count);

        System.out.println("\n===== GROUP BY DESCRIPTION =====");
        String hql5 = "SELECT description, COUNT(*) FROM product GROUP BY description";
        List<Object[]> result = session.createQuery(hql5).list();

        for(Object[] row : result){
            System.out.println(row[0] + " -> " + row[1]);
        }

        System.out.println("\n===== MINIMUM PRICE =====");
        String hql6 = "SELECT MIN(price) FROM product";
        Double minPrice = session.createQuery(hql6, Double.class).uniqueResult();
        System.out.println("Minimum Price: " + minPrice);

        System.out.println("\n===== MAXIMUM PRICE =====");
        String hql7 = "SELECT MAX(price) FROM product";
        Double maxPrice = session.createQuery(hql7, Double.class).uniqueResult();
        System.out.println("Maximum Price: " + maxPrice);

        System.out.println("\n===== PRODUCTS BETWEEN PRICE 20 AND 200 =====");
        String hql8 = "FROM product WHERE price BETWEEN :min AND :max";

        List<product> rangeProducts = session.createQuery(hql8, product.class)
                .setParameter("min", 20)
                .setParameter("max", 200)
                .list();

        for(product p : rangeProducts){
            System.out.println(p);
        }

        System.out.println("\n===== NAMES ENDING WITH 'p' =====");
        String hql9 = "FROM product WHERE name LIKE '%p'";
        List<product> like1 = session.createQuery(hql9, product.class).list();

        for(product p : like1){
            System.out.println(p);
        }

        System.out.println("\n===== NAMES CONTAINING 'oo' =====");
        String hql10 = "FROM product WHERE name LIKE '%oo%'";
        List<product> like2 = session.createQuery(hql10, product.class).list();

        for(product p : like2){
            System.out.println(p);
        }

        System.out.println("\n===== NAMES WITH EXACTLY 5 CHARACTERS =====");
        String hql11 = "FROM product WHERE name LIKE '_____'";
        List<product> like3 = session.createQuery(hql11, product.class).list();

        for(product p : like3){
            System.out.println(p);
        }

        System.out.println("\n===== HIBERNATE EXECUTION COMPLETED =====");

        session.close();
        factory.close();
    }
}