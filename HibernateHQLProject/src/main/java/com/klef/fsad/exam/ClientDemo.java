package com.klef.fsad.exam;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. View All");
        System.out.println("3. Update");
        System.out.println("4. Delete");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                sc.nextLine();
                System.out.print("Enter service name: ");
                String name = sc.nextLine();

                System.out.print("Enter status: ");
                String status = sc.nextLine();

                Service s = new Service(name, status);
                session.save(s);
                System.out.println("Inserted successfully");
                break;

            case 2:
                List<Service> list = session.createQuery("from Service", Service.class).list();

                for (Service ser : list) {
                    System.out.println(
                            ser.getId() + " " + ser.getName() + " " + ser.getStatus());
                }
                break;

            case 3:
                System.out.print("Enter ID to update: ");
                int uid = sc.nextInt();
                sc.nextLine();

                Service us = session.get(Service.class, uid);
                if (us != null) {
                    System.out.print("New name: ");
                    us.setName(sc.nextLine());

                    System.out.print("New status: ");
                    us.setStatus(sc.nextLine());

                    session.update(us);
                    System.out.println("Updated");
                }
                break;

            case 4:
                System.out.print("Enter ID to delete: ");
                int did = sc.nextInt();

                Service ds = session.get(Service.class, did);
                if (ds != null) {
                    session.delete(ds);
                    System.out.println("Deleted");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        tx.commit();
        session.close();
        factory.close();
        sc.close();
    }
}