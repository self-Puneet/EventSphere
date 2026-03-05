package cloud.nexiotech.eventsphere.dtos;

import java.util.List;

public record JwtUserContext(
        String userId,
        String email,
        String orgId,
        String primeRole,
        List<String> roles,
        List<String> permissions
) {}