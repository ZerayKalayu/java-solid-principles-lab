package com.yarez.solid.GOOD.DIP.registration;

import java.util.ArrayList;
import java.util.List;

/** Test double: no database needed. */
public class InMemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>();

    @Override public void save(User user) {
        users.add(user);
        System.out.printf("[Memory] Saved user %s at %s%n", user.email(), user.createdAt());
    }

    public List<User> all() { return List.copyOf(users); }
}
