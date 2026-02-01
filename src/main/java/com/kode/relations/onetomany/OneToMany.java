package com.kode.relations.onetomany;

import com.kode.relations.onetomany.entity.Laptop;
import com.kode.relations.onetomany.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class OneToMany {

    public static void main(String[] args) {


        Laptop l = Laptop.builder().lId(101).lName("hp").build();
        Laptop l1 = Laptop.builder().lId(102).lName("hp2").build();
        Student s = Student.builder().sId(1).sName("kode").build();
        s.addLaptop(l);
        s.addLaptop(l1);


        //Student s1 = Student.builder().sId(2).sName("kode2").laptop(l1).build();


        Laptop l2 = Laptop.builder().lId(103).lName("hp3").student(s).build();
        Student s2 = Student.builder().sId(3).sName("kode3").build();
        s2.addLaptop(l2);


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClasses(Laptop.class, Student.class);
        cfg.configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        //session.persist(s);
        //session.persist(s2);

        Student student = session.find(Student.class, s2.getSId());
        System.out.println(student);
        System.out.println(student.getLaptops());


        transaction.commit();
        session.close();
    }
}
