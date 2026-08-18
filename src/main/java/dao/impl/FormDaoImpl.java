package dao.impl;


import dao.FormDao;
import dto.FormDto;
import entity.FormEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class FormDaoImpl implements FormDao {
    @Override
    public boolean saveData(FormEntity formEntity) {
        Configuration configuration= new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory=configuration.buildSessionFactory();

        Session session= sessionFactory.openSession();

        Transaction transaction=session.beginTransaction();

        session.persist(formEntity);

        transaction.commit();

        session.close();

        sessionFactory.close();

        return true;
    }
}
