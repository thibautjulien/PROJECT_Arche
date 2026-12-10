package be.thibaut.arche.api.utils;

import be.thibaut.arche.api.model.user.UserContext;
import be.thibaut.arche.dl.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {

    private final JwtBuilder jwtBuilder;
    private final JwtParser jwtParser;

    private final long accessTokenValidity;  // en secondes (15 minutes)
    private final long refreshTokenValidity; // en secondes (7 jours)

    public JwtUtils(
            @Value("${jwt.secret}") String jwtSecret,
            @Value("${jwt.accessTokenValidity}") long accessTokenValidity,
            @Value("${jwt.refreshTokenValidity}") long refreshTokenValidity
    ) {
        this.accessTokenValidity = accessTokenValidity;
        this.refreshTokenValidity = refreshTokenValidity;

        SecretKey secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        jwtBuilder = Jwts.builder().signWith(secretKey);
        jwtParser = Jwts.parser().verifyWith(secretKey).build();
    }

    /**
     * Génère un access token JWT court terme.
     * Envoyé dans l'en-tête Authorization à chaque requête.
     * @param user utilisateur authentifié
     * @return token JWT signé de type "access" (validité 15 minutes)
     */
    public String generateToken(User user) {
        return jwtBuilder
                .subject(user.getEmail())
                .claim("id", user.getId())
                .claim("role", user.getRole().name())
                .claim("type", "access")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenValidity * 1000))
                .compact();
    }

    /**
     * Génère un refresh token JWT long terme.
     * Utilisé uniquement pour obtenir un nouvel access token, jamais pour accéder à l'API.
     * @param user utilisateur authentifié
     * @return token JWT signé de type "refresh" (validité 7 jours)
     */
    public String generateRefreshToken(User user) {
        return jwtBuilder
                .subject(user.getEmail())
                .claim("id", user.getId())
                .claim("role", user.getRole().name())
                .claim("type", "refresh")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + refreshTokenValidity * 1000))
                .compact();
    }

    /**
     * Vérifie la signature et l'expiration du token, puis extrait son contenu.
     * @param token JWT signé
     * @return claims du token
     * @throws io.jsonwebtoken.JwtException si le token est invalide, falsifié ou expiré
     */
    public Claims parseToken(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();
    }

    /**
     * Extrait l'email de l'utilisateur.
     * @param token JWT
     * @return email (subject du token)
     */
    public String getEmail(String token) {
        return parseToken(token).getSubject();
    }

    /**
     * Extrait l'id de l'utilisateur.
     * @param token JWT
     * @return id de l'utilisateur
     */
    public Integer getId(String token) {
        return parseToken(token).get("id", Integer.class);
    }

    /**
     * Extrait le rôle de l'utilisateur.
     * @param token JWT
     * @return nom du rôle (ADMIN, VETERINARIAN, KEEPER)
     */
    public String getRole(String token) {
        return parseToken(token).get("role", String.class);
    }

    /**
     * Vérifie que le token est un access token.
     * Empêche d'utiliser un refresh token (7 jours) pour accéder à l'API.
     * @param token JWT
     * @return true si le claim "type" vaut "access"
     */
    public boolean isAccessToken(String token) {
        return "access".equals(parseToken(token).get("type", String.class));
    }

    /**
     * Vérifie que le token est un refresh token.
     * @param token JWT
     * @return true si le claim "type" vaut "refresh"
     */
    public boolean isRefreshToken(String token) {
        return "refresh".equals(parseToken(token).get("type", String.class));
    }

    /**
     * Reconstruit l'utilisateur connecté à partir du token.
     * @param token JWT
     * @return UserContext avec id, email et rôle
     */
    public UserContext getUser(String token) {
        return new UserContext(
                getId(token),
                getEmail(token),
                getRole(token)
        );
    }
}