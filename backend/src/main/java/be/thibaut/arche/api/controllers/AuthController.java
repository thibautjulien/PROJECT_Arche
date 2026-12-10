package be.thibaut.arche.api.controllers;

import be.thibaut.arche.api.model.auth.requests.LoginRequest;
import be.thibaut.arche.api.model.auth.requests.RefreshRequest;
import be.thibaut.arche.api.model.auth.responses.TokenResponse;
import be.thibaut.arche.api.model.user.responses.UserResponse;
import be.thibaut.arche.api.utils.JwtUtils;
import be.thibaut.arche.bll.services.AuthService;
import be.thibaut.arche.dl.entities.User;
import io.jsonwebtoken.JwtException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = authService.login(request.email(), request.password());
        return ResponseEntity.ok(buildTokenResponse(user));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        String token = request.refreshToken();

        if (!jwtUtils.isRefreshToken(token)) {
            throw new JwtException("Le token fourni n'est pas un refresh token");
        }

        User user = authService.findByEmail(jwtUtils.getEmail(token));
        return ResponseEntity.ok(buildTokenResponse(user));
    }

    private TokenResponse buildTokenResponse(User user) {
        return new TokenResponse(
                UserResponse.fromUser(user),
                jwtUtils.generateToken(user),
                jwtUtils.generateRefreshToken(user)
        );
    }
}