package com.telusko;

import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
// 1. ADDED: The strict import for the Query tool
import org.hibernate.query.Query;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("Initializing Database Connection...");

        // 1. Securely load credentials
        Dotenv dotenv = Dotenv.load();
        Configuration config = new Configuration().configure();
        config.setProperty("hibernate.connection.url", dotenv.get("DB_URL"));
        config.setProperty("hibernate.connection.username", dotenv.get("DB_USER"));
        config.setProperty("hibernate.connection.password", dotenv.get("DB_PASS"));

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            // 2. Insert 5 Records
            System.out.println("\n--- STEP 1: INSERTING 5 RECORDS ---");

            Alien a1 = new Alien(101, "Navin", "Java");
            Alien a2 = new Alien(102, "Kiran", "Android");
            Alien a3 = new Alien(103, "Pravin", "Python");
            Alien a4 = new Alien(104, "Harsh", "React");
            Alien a5 = new Alien(105, "Ramesh", "Node.js");

            session.persist(a1);
            session.persist(a2);
            session.persist(a3);
            session.persist(a4);
            session.persist(a5);

            transaction.commit();
            System.out.println("Data successfully written to database.");

            // 3. Read All Records
            System.out.println("\n--- STEP 2: READING ALL RECORDS ---");

            session.beginTransaction();

            // 2. MODIFIED: We now hold the search tool in a variable first.
            Query<Alien> searchRadio = session.createQuery("FROM Alien", Alien.class);

            // 3. MODIFIED: We execute the search as a separate command.
            List<Alien> aliens = searchRadio.list();

            for (Alien alien : aliens) {
                System.out.println("Fetched: " + alien);
            }
            session.getTransaction().commit();

        } catch (Exception e) {
            // MODIFIED: Added the .isActive() strict state check
            if (session.getTransaction() != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            System.err.println("Database operation failed.");
            e.printStackTrace();
        }
        finally {
            session.close();
            factory.close();
            System.out.println("\nConnection Closed.");
        }
    }
}