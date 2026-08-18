package dto;


import constants.Gender;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class FormDto {
    private String userName;
    private String userEmail;
    private String userPassword;
    private long phoneNumber;
    private String address;
    private int pincode;
    private Gender gender;
}
