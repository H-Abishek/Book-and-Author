package com.cordinalityRatio.one_to_one;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter the book: name, price, noOfpage");
    	Book b = new Book(sc.next(), sc.nextInt(), sc.nextInt());
    	System.out.println("Enter name, gender, age, address");
    	String name = sc.next();
    	String gender = sc.next();
    	int age = sc.nextInt();
    	sc.nextLine();  // <-- fixes the issue
    	String address = sc.nextLine();
    	Author a = new Author(name,gender, age,address);
    	b.setAuthor(a);
    	SessionFactory sessionfactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();	
    	
    	Session session =  sessionfactory.openSession();
    	Transaction trans = session.beginTransaction();
    	session.persist(b);
    	trans.commit();
    	session.close();
    	sessionfactory.close();
    	sc.close();
    }
}
