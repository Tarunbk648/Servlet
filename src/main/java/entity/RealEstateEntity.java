package entity;


import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RealEstate_info")
@Data@NoArgsConstructor
public class RealEstateEntity {
    @Id
    @Column(name="user_Id")
    private int user_Id;

    @Column(name="user_Name")
    private String user_Name;

    @Column(name="user_Email")
    private String user_Email;
}
