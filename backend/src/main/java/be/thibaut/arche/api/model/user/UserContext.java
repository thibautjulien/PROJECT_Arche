package be.thibaut.arche.api.model.user;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public record UserContext(
        Integer id,
        String email,
        String role
) {
    /**
     * Retourne les autorités Spring Security de l'utilisateur.
     * @return List avec un seul GrantedAuthority basé sur le rôle
     */
    public List<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }
}
