package be.thibaut.arche.bll.services;

import be.thibaut.arche.dl.entities.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {

    User login(String email, String password);

    User findByEmail(String email);
}