package my.webstore.http.response;

import my.webstore.user.Role;

// role included
public record UserResponseForAdmin(
        String firstName,
        String lastName,
        String email,
        Role role) {
}
