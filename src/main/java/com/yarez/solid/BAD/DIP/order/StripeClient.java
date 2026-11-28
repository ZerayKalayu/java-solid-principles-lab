package com.yarez.solid.BAD.DIP.order;

public class StripeClient {
    public void charge(double amount) {
        System.out.printf("[Stripe] Charged %.2f%n", amount); }
}
