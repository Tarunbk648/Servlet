package dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class RealEstateDto {
    private int user_Id;
    private String user_Name;
    private String user_Email;

}
