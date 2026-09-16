package com.xworkz.onetoone.service;

import com.xworkz.onetoone.dao.DoctorImpl;
import com.xworkz.onetoone.doctor.Doctor;
import com.xworkz.onetoone.entity.DoctorEntity;
import com.xworkz.onetoone.entity.PatientEntity;
import com.xworkz.onetoone.patient.Patient;

public class DoctorServiceImpl {


    public boolean saveData(Patient patient, Doctor doctor){
        DoctorImpl doctorimpl= new DoctorImpl();

        PatientEntity patientEntity= new PatientEntity();
        patientEntity.setPatientId(patient.getPatientId());
        patientEntity.setPatientName(patient.getPatientName());
        patientEntity.setPatientEmail(patient.getPatientEmail());

        DoctorEntity doctorEntity= new DoctorEntity();
        doctorEntity.setDoctorId(doctor.getDoctorId());
        doctorEntity.setDoctorName(doctor.getDoctorName());
        doctorEntity.setDoctorSpecialization(doctor.getDoctorSpecialization());
        doctorEntity.setPatient(patientEntity);

        return doctorimpl.saveData(patientEntity,doctorEntity);

    }
}
