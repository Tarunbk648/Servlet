package entity;


import constants.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name="FormServlet_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormEntity {
    @Id
    @Column(name="userName")
    private String userName;

    @Column(name="userEmail")
    private String userEmail;

    @Column(name="userPassword")
    private String userPassword;

    @Column(name="phoneNumber")
    private long phoneNumber;

    @Column(name="userAddress")
    private String address;

    @Column(name="Address_pincode")
    private int pincode;

    
    @Column(name="user_gender")
    private Gender gender;
}
