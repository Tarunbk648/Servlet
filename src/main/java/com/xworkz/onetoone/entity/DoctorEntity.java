package com.xworkz.onetoone.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="doctor_info")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorEntity {
    @Id
    @Column(name="doctor_Id")
    private int doctorId;

    @Column(name="doctor_Name")
    private String doctorName;

    @Column(name="doctor_Specialization")
    private String doctorSpecialization;

    @OneToOne
    @JoinColumn(name="patient_Id")
    private PatientEntity patient;
}
