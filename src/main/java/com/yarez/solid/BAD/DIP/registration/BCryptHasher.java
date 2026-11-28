package com.yarez.solid.BAD.DIP.registration;

/** Demo only: a fake hash, NOT secure. */
public class BCryptHasher {
    public String hash(String password) { return "bcrypt$" + Integer.toHexString(password.hashCode()); }
}
