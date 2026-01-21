package com.lab.main;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import com.lab.model.Product;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        // Insert sample products
        session.save(new Product("Laptop","Electronics",55000,10));
        session.save(new Product("Mobile","Electronics",25000,5));
        session.save(new Product("Chair","Furniture",3000,20));
        session.save(new Product("Table","Furniture",6000,15));
        session.save(new Product("Pen","Stationery",20,100));
        session.save(new Product("Notebook","Stationery",60,0));
        session.save(new Product("Printer","Electronics",12000,3));

        session.getTransaction().commit();

        session.beginTransaction();

        // 3a Ascending order by price
        List<Product> asc = session.createQuery(
            "from Product order by price asc", Product.class).getResultList();

        // 3b Descending order by price
        List<Product> desc = session.createQuery(
            "from Product order by price desc", Product.class).getResultList();

        // 4 Sort by quantity highest first
        List<Product> qty = session.createQuery(
            "from Product order by quantity desc", Product.class).getResultList();

        // 5 Pagination
        List<Product> first3 = session.createQuery("from Product", Product.class)
                .setFirstResult(0).setMaxResults(3).getResultList();

        List<Product> next3 = session.createQuery("from Product", Product.class)
                .setFirstResult(3).setMaxResults(3).getResultList();

        // 6 Aggregate queries
        Long total = session.createQuery(
            "select count(p) from Product p", Long.class).uniqueResult();

        Long available = session.createQuery(
            "select count(p) from Product p where quantity > 0", Long.class).uniqueResult();

        List<Object[]> groupCount = session.createQuery(
            "select description, count(*) from Product group by description", Object[].class).getResultList();

        Object[] minMax = session.createQuery(
            "select min(price), max(price) from Product", Object[].class).uniqueResult();

        // 7 Group by description
        List<Object[]> groupByDesc = session.createQuery(
            "select description, count(*) from Product group by description", Object[].class).getResultList();

        // 8 Price range
        List<Product> range = session.createQuery(
            "from Product where price between 1000 and 30000", Product.class).getResultList();

        // 9 LIKE queries
        List<Product> start = session.createQuery(
            "from Product where name like 'P%'", Product.class).getResultList();

        List<Product> end = session.createQuery(
            "from Product where name like '%r'", Product.class).getResultList();

        List<Product> contain = session.createQuery(
            "from Product where name like '%o%'", Product.class).getResultList();

        List<Product> length = session.createQuery(
            "from Product where length(name)=5", Product.class).getResultList();

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}
