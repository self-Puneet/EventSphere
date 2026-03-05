package cloud.nexiotech.eventsphere.security;

import cloud.nexiotech.eventsphere.dtos.JwtUserContext;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String base64Secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey key;

    @PostConstruct
    public void init() {
        byte[] keyBytes = Decoders.BASE64.decode(base64Secret);
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(JwtUserContext context) {

        return Jwts.builder()
                .subject(context.email())
                .claim("user_id", context.userId())
                .claim("org_id", context.orgId())
                .claim("prime_role", context.primeRole())
                .claim("roles", context.roles())
                .claim("permissions", context.permissions())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    private Claims extractClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractUserId(String token) {
        return extractClaims(token).get("user_id", String.class);
    }

    public String extractOrgId(String token) {
        return extractClaims(token).get("org_id", String.class);
    }

    public List<String> extractRoles(String token) {
        return extractClaims(token).get("roles", List.class);
    }

    public String extractPrimeRoles(String token) {
        return extractClaims(token).get("prime_role", String.class);
    }

    public List<String> extractPermissions(String token) {
        return extractClaims(token).get("permissions", List.class);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {

        Claims claims = extractClaims(token);

        boolean expired = claims
                .getExpiration()
                .before(new Date());

        String username = claims.getSubject();

        return username.equals(userDetails.getUsername()) && !expired;
    }
}
