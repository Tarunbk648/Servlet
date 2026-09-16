package com.xworkz.onetoone.patient;

import lombok.*;

@Data
@ToString
@Getter
@Setter
@EqualsAndHashCode
public class Patient {
    private int patientId;
    private String patientName;
    private String patientEmail;
}
