package com.kode;

import com.kode.entity.Alien;
import com.kode.entity.Laptop;
import com.kode.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class EmbeddableMain {
    public static void main(String[] args) {
        System.out.println( "Hello World!" );
        List<Laptop> laptopList = new ArrayList<>();
        Laptop laptop = Laptop.builder().ram(2).brand("hp").model("lt").dummy("dumm").build();
        Laptop laptop1 = Laptop.builder().ram(3).brand("dell").model("lt").dummy("dumm").build();

        laptopList.add(laptop);
        laptopList.add(laptop1);

        Alien alien = Alien.builder().id(1).tech("java").name("kode").laptop(laptopList)
                .build();


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClasses(com.kode.entity.Alien.class,com.kode.entity.Laptop.class);
        cfg.configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(alien);
        transaction.commit();
        session.close();
    }
}
