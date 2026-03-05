package cloud.nexiotech.eventsphere.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class LoginRequestDto {

    @Email
    @NotBlank
    private String email;

    @Size(min = 6, max = 12, message = "password must be between 6 and 12 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*?&]{4,}$", message = "Password must contain at least 1 letter and 1 number")
    @NotBlank(message = "password cannot be blank")
    private String password;
}
