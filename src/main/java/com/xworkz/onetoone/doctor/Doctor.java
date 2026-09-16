package com.xworkz.onetoone.doctor;

import com.xworkz.onetoone.patient.Patient;
import lombok.*;

@Data
@ToString
@Getter
@Setter
@EqualsAndHashCode
public class Doctor {
    private int doctorId;
    private String doctorName;
    private String doctorSpecialization;
    private Patient patient;
}
