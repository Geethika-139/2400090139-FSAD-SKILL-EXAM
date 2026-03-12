package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Invoice.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Invoice i1 = new Invoice(1,"Laptop","2026-03-12","Paid",75000);
        Invoice i2 = new Invoice(2,"Mobile","2026-03-10","Pending",25000);
        Invoice i3 = new Invoice(3,"Headphones","2026-03-08","Paid",5000);

        session.persist(i1);
        session.persist(i2);
        session.persist(i3);

        tx.commit();

        System.out.println("Records Inserted");

        Query q = session.createQuery("from Invoice");
        List<Invoice> list = q.list();

        for(Invoice inv : list)
        {
            System.out.println(inv);
        }

        session.close();
        factory.close();
    }
}