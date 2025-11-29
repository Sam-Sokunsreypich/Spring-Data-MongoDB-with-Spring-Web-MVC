package co.istad.itpmongodb.dto;

public record UpdateUserRequest(
        String name,
        String email
) {
}
