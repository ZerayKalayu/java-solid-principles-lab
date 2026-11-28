package com.yarez.solid.BAD.DIP.registration;

import java.time.LocalDateTime;

public record User(String email, String passwordHash, LocalDateTime createdAt) {}
