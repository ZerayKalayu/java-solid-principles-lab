package com.yarez.solid.GOOD.SRP.checkout;

/** Reason to change: notification channel or wording. */
public class OrderNotifier {
    public void confirm(Order order) {
        System.out.printf("[EMAIL] To %s: your order total is %.2f%n", order.customerEmail(), order.total());
    }
}
