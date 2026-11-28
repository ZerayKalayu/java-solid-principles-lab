package com.yarez.solid.GOOD.SRP.checkout;

/** Reason to change: invoice format. */
public class InvoiceGenerator {
    public void print(Order order) {
        System.out.printf("[INVOICE] %s | items=%d | total=%.2f%n",
                order.customerEmail(), order.items().size(), order.total());
    }
}
