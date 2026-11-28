package com.yarez.solid.GOOD.DIP.registration;

import java.time.Clock;
import java.time.LocalDateTime;

/** Depends on abstractions for storage, hashing and time. */
public class UserRegistration {
    private final UserRepository repository;
    private final PasswordHasher hasher;
    private final Clock clock;

    public UserRegistration(UserRepository repository, PasswordHasher hasher, Clock clock) {
        this.repository = repository;
        this.hasher = hasher;
        this.clock = clock;
    }

    public User register(String email, String password) {
        User user = new User(email, hasher.hash(password), LocalDateTime.now(clock));
        repository.save(user);
        return user;
    }
}
