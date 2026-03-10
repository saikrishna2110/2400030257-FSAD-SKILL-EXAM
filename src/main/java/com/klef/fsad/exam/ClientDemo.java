package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        
        Product p = new Product("Laptop","Gaming Laptop","Available",new Date());

        session.save(p);

        tx.commit();

        System.out.println("Product Inserted Successfully");

     

        Transaction tx2 = session.beginTransaction();

        Product obj = session.get(Product.class,1);

        if(obj!=null)
        {
            session.delete(obj);
            System.out.println("Product Deleted Successfully");
        }

        tx2.commit();

        session.close();
    }
}