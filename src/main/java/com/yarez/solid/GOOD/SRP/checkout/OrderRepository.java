package com.yarez.solid.GOOD.SRP.checkout;

/** Reason to change: how orders are stored. */
public class OrderRepository {
    public void save(Order order) {
        System.out.printf("[DB] Saved order for %s, total %.2f%n", order.customerEmail(), order.total());
    }
}
