package cloud.nexiotech.eventsphere.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@RequiredArgsConstructor
public class LoginResponseDto {
    private final String token;
    private final JwtUserContext userContext;
}
