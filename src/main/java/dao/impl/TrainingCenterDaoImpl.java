package dao.impl;

import dao.TrainingCenterDao;
import entity.TrainingCenterEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TrainingCenterDaoImpl implements TrainingCenterDao {
    @Override
    public boolean save(TrainingCenterEntity trainingCenterEntity) {
        EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("com.xworkz");
        EntityManager entityManager=entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(trainingCenterEntity);
        entityManager.getTransaction().commit();
        entityManager.close();
        entityManagerFactory.close();
        return true;
    }
}
