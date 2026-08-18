package dao.impl;

import dao.EducationPlatformDao;
import entity.EducationPlatformEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import service.EducationPlatformServiceDao;

public class EducationPlatformImpl implements EducationPlatformDao {
    @Override
    public boolean saveData(EducationPlatformEntity educationPlatformEntity) {
        try {
            Configuration configuration= new Configuration().configure();
            SessionFactory sessionFactory= configuration.buildSessionFactory();

            Session session= sessionFactory.openSession();

            Transaction transaction= session.beginTransaction();

            session.persist(educationPlatformEntity);

            transaction.commit();

            session.close();

            sessionFactory.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error saving data: " + e.getMessage());
            return false;
        }
    }
}
