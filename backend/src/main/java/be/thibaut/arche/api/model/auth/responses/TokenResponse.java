package be.thibaut.arche.api.model.auth.responses;

import be.thibaut.arche.api.model.user.responses.UserResponse;

public record TokenResponse(
        UserResponse user,
        String accessToken,
        String refreshToken
) {
}