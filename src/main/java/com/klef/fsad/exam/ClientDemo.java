package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();   // automatically loads hibernate.cfg.xml

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Shipment");
        System.out.println("2. View Shipment by ID");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            Shipment s = new Shipment();

           
            s.setName("Laptop Delivery");
            s.setDescription("Dell Laptop Shipment");
            s.setStatus("In Transit");
            s.setDate(new Date());

            Transaction tx = session.beginTransaction();
            session.save(s);
            tx.commit();

            System.out.println("Shipment Inserted Successfully");
        }
        else if(choice == 2)
        {
            System.out.println("Enter Shipment ID:");
            int id = sc.nextInt();

            Shipment s = session.get(Shipment.class, id);

            if(s != null)
            {
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Description: " + s.getDescription());
                System.out.println("Date: " + s.getDate());
                System.out.println("Status: " + s.getStatus());
            }
            else
            {
                System.out.println("Shipment Not Found");
            }
        }

        session.close();
        sf.close();
        sc.close();
    }
}