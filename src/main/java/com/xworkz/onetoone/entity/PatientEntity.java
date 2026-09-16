package com.xworkz.onetoone.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="patient_info")
@Data
@NoArgsConstructor
public class PatientEntity {
    @Id
    private int patientId;

    @Column(name="patient_name")
    private String patientName;

    @Column(name="patient_Email")
    private String patientEmail;
}
