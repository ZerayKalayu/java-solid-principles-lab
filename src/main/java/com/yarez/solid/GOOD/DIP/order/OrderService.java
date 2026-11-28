package com.yarez.solid.GOOD.DIP.order;

/** Depends only on abstractions; concrete adapters are chosen by the caller (composition root). */
public class OrderService {
    private final PaymentPort payment;
    private final NotificationPort notifier;

    public OrderService(PaymentPort payment, NotificationPort notifier) {
        this.payment = payment;
        this.notifier = notifier;
    }

    public void checkout(String email, double amount) {
        payment.charge(amount);
        notifier.send(email, "Payment of " + String.format("%.2f", amount) + " received");
    }
}
