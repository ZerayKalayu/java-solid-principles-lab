package com.yarez.solid.GOOD.DIP.registration;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

public class Main {
    public static void main(String[] args) {
        PasswordHasher hasher = new BCryptPasswordHasher();

        // "Production" wiring
        new UserRegistration(new MySqlUserRepository(), hasher, Clock.systemDefaultZone())
                .register("alice@example.com", "s3cret");

        // "Test" wiring: in-memory repository and a fixed clock give a predictable result
        Clock fixed = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);
        InMemoryUserRepository fake = new InMemoryUserRepository();
        new UserRegistration(fake, hasher, fixed).register("test@example.com", "pw");
        System.out.println("Users in fake repository: " + fake.all().size());
    }
}
