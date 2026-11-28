package com.yarez.solid.GOOD.DIP.order;

public class Main {
    public static void main(String[] args) {
        NotificationPort mail = new SmtpNotificationAdapter();

        new OrderService(new StripePaymentAdapter(), mail).checkout("alice@example.com", 120.0);

        // Swapping the payment provider needs no change to OrderService.
        new OrderService(new PayPalPaymentAdapter(), mail).checkout("bob@example.com", 75.0);
    }
}
