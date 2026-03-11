package com.klef.fsad.examm;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DepartmentController
{
    SessionFactory sf;
    Session session;
    Transaction tx;

    public DepartmentController()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        sf = cfg.buildSessionFactory();
        session = sf.openSession();
    }

    public void insertDepartment(Department dept)
    {
        tx = session.beginTransaction();
        session.save(dept);
        tx.commit();

        System.out.println("Department Inserted Successfully");
    }

    public void deleteDepartment(int id)
    {
        tx = session.beginTransaction();

        Department d = session.get(Department.class, id);

        if(d != null)
        {
            session.delete(d);
            System.out.println("Department Deleted Successfully");
        }
        else
        {
            System.out.println("Department Not Found");
        }

        tx.commit();
    }
}