package be.thibaut.arche.api.model.user.responses;

import be.thibaut.arche.dl.entities.User;

public record UserResponse(
        Integer id,
        String firstName,
        String lastName,
        String email,
        String role
) {
    public static UserResponse fromUser(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}