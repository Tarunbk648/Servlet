package dto;

import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class EducationPlatformDto {
    private String userName;
    private String userEmail;
    private String password;
}
