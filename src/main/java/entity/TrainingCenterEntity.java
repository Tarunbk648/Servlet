package entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
@Entity
@Table(name="trainingcenter_info")
public class TrainingCenterEntity {

    @Id
    @Column(name="student_Id")
    private int studentId;

    @Column(name="student_Name")
    private String studentName;

    @Column(name="student_Email")
    private String studentEmail;

    @Column(name="student_Password")
    private String studentPassword;

    @Column(name="student_Address")
    private String studentAddress;
}
