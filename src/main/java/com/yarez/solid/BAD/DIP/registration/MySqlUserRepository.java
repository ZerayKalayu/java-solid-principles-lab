package com.yarez.solid.BAD.DIP.registration;

public class MySqlUserRepository {
    public void save(User user) {
        System.out.printf("[MySQL] INSERT user %s hash=%s at %s%n", user.email(), user.passwordHash(), user.createdAt());
    }
}
