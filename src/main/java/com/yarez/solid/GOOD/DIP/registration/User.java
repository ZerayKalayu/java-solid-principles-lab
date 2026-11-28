package com.yarez.solid.GOOD.DIP.registration;

import java.time.LocalDateTime;

public record User(String email, String passwordHash, LocalDateTime createdAt) {}
