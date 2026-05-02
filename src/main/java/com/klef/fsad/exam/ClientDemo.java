package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Shipment s1 = new Shipment(101, "Laptop Shipment", "02-05-2026", "Packed", "Hyderabad", "Chennai", "BlueDart");
        Shipment s2 = new Shipment(102, "Book Shipment", "03-05-2026", "Dispatched", "Vijayawada", "Bangalore", "DTDC");
        Shipment s3 = new Shipment(103, "Mobile Shipment", "04-05-2026", "Delivered", "Mumbai", "Delhi", "FedEx");

        session.save(s1);
        session.save(s2);
        session.save(s3);

        tx.commit();
        System.out.println("Shipment records inserted successfully");

        Transaction tx2 = session.beginTransaction();

        Query query = session.createQuery("delete from Shipment where id = :shipmentId");
        query.setParameter("shipmentId", 102);
        int count = query.executeUpdate();

        tx2.commit();
        System.out.println(count + " shipment record deleted successfully");

        session.close();
        sf.close();
    }
}
