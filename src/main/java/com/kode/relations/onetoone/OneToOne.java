package com.kode.relations.onetoone;

import com.kode.relations.onetoone.entity.Laptop;
import com.kode.relations.onetoone.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOne {

    public static void main(String[] args) {
        Laptop l = Laptop.builder().lId(101).lName("hp").build();
        Student s = Student.builder().sId(1).sName("kode").laptop(l).build();

        Laptop l1 = Laptop.builder().lId(102).lName("hp2").build();
        Student s1 = Student.builder().sId(2).sName("kode2").laptop(l1).build();

        Laptop l2 = Laptop.builder().lId(103).lName("hp3").build();
        Student s2 = Student.builder().sId(3).sName("kode3").laptop(l2).build();


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClasses(Laptop.class, Student.class);
        cfg.configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(s);
        session.persist(s1);
        session.persist(s2);
       // session.persist(l);
        //session.persist(l1);
        //session.persist(l2);
        transaction.commit();
        session.close();
    }
}
