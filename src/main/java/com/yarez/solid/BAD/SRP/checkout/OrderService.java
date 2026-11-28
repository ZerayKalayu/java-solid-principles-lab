package com.yarez.solid.BAD.SRP.checkout;

import java.util.List;

/**
 * VIOLATES SRP: validation, pricing, persistence, email and invoicing all live in one class.
 * Pain: a new tax rule, a new email wording and a DB schema change all edit this same file,
 * so unrelated changes collide and every change risks breaking the other responsibilities.
 */
public class OrderService {

    public void placeOrder(String email, List<OrderItem> items) {
        // 1. validation
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order has no items");
        }

        // 2. pricing
        double total = 0;
        for (OrderItem i : items) {
            total += i.quantity() * i.unitPrice();
        }
        if (total > 100) {
            total = total * 0.90;
        }

        // 3. persistence
        System.out.printf("[DB] Saved order for %s, total %.2f%n", email, total);

        // 4. notification
        System.out.printf("[EMAIL] To %s: your order total is %.2f%n", email, total);

        // 5. invoice
        System.out.printf("[INVOICE] %s | items=%d | total=%.2f%n", email, items.size(), total);
    }
}
