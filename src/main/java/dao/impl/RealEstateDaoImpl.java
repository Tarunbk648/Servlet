package dao.impl;

import dao.RealEstateDao;
import entity.RealEstateEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class RealEstateDaoImpl implements RealEstateDao {
    @Override
    public boolean saveData(RealEstateEntity realEstateEntity) {
        Configuration configuration= new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory= configuration.buildSessionFactory();

        Session session= sessionFactory.openSession();

        Transaction transaction= session.beginTransaction();

        session.persist(realEstateEntity);

        transaction.commit();

        session.close();

        sessionFactory.close();

        return true;
    }
}
