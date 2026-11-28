package com.yarez.solid.GOOD.DIP.registration;

public interface PasswordHasher {
    String hash(String password);
}
