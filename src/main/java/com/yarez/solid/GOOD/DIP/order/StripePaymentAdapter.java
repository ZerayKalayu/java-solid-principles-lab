package com.yarez.solid.GOOD.DIP.order;

public class StripePaymentAdapter implements PaymentPort {
    @Override public void charge(double amount) { System.out.printf("[Stripe] Charged %.2f%n", amount); }
}
