package dao.impl;

import dao.BloodBankDao;
import entity.BloodBankEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class BloodBankDaoImpl implements BloodBankDao {
    @Override
    public boolean save(BloodBankEntity bloodBankEntity) {
        EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("com.xworkz");
        EntityManager entityManager=entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(bloodBankEntity);
        entityManager.getTransaction().commit();
        entityManager.close();
        entityManagerFactory.close();
        System.out.println("DATA SAVED SUCCESSFULLY");
        return true;
    }
}
