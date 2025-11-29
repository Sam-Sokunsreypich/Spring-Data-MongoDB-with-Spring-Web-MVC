package co.istad.itpmongodb.dto;


import jakarta.validation.constraints.NotNull;

public record CreateUserRequest(

        @NotNull(message = "name is required")
        String name,

        @NotNull(message = "email is required")
        String email,

        @NotNull(message = "username is required")
        String username,

        @NotNull(message = "password is required")
        String password
) {
}
