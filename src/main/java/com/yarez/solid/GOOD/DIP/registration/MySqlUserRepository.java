package com.yarez.solid.GOOD.DIP.registration;

public class MySqlUserRepository implements UserRepository {
    @Override public void save(User user) {
        System.out.printf("[MySQL] INSERT user %s hash=%s at %s%n", user.email(), user.passwordHash(), user.createdAt());
    }
}
