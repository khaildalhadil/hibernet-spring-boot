package org.khalid;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Student s = new Student(6, "Mohu", 30);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.khalid.Student.class)
                .configure()
                .buildSessionFactory();


        Session session = sf.openSession();
        Transaction tr = session.beginTransaction();

        session.persist(s);

        tr.commit();

        sf.close();
//        System.out.println(s);
    }
}
