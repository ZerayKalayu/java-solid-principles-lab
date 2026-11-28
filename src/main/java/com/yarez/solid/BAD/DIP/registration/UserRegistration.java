package com.yarez.solid.BAD.DIP.registration;

import java.time.LocalDateTime;

/**
 * VIOLATES DIP: creates its own repository and hasher and reads the system clock directly.
 * Pain: untestable without a real database, and the createdAt value can never be controlled in a test.
 */
public class UserRegistration {
    private final MySqlUserRepository repository = new MySqlUserRepository();
    private final BCryptHasher hasher = new BCryptHasher();

    public User register(String email, String password) {
        User user = new User(email, hasher.hash(password), LocalDateTime.now());
        repository.save(user);
        return user;
    }
}
