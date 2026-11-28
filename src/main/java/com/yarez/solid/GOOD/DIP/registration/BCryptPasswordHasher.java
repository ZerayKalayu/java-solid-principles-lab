package com.yarez.solid.GOOD.DIP.registration;

/** Demo only: a fake hash, NOT secure. */
public class BCryptPasswordHasher implements PasswordHasher {
    @Override public String hash(String password) { return "bcrypt$" + Integer.toHexString(password.hashCode()); }
}
