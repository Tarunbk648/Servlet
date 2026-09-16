package com.xworkz.onetoone.dao;

import com.xworkz.onetoone.entity.DoctorEntity;
import com.xworkz.onetoone.entity.PatientEntity;
import com.xworkz.onetoone.patient.Patient;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DoctorImpl {
    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("com.xworkz");
    EntityManager entityManager = entityManagerFactory.createEntityManager();

    public boolean saveData(PatientEntity patientEntity,DoctorEntity doctorEntity) {
        entityManager.getTransaction().begin();
        entityManager.persist(patientEntity);
        entityManager.persist(doctorEntity);
        entityManager.getTransaction().commit();
        return true;
    }

}







