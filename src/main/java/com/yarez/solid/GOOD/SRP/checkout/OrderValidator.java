package com.yarez.solid.GOOD.SRP.checkout;

import java.util.List;

/** Reason to change: validation rules. */
public class OrderValidator {
    public void validate(String email, List<OrderItem> items) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order has no items");
        }
    }
}
