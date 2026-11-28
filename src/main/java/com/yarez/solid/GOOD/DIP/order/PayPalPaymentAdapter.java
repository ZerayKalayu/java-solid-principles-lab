package com.yarez.solid.GOOD.DIP.order;

public class PayPalPaymentAdapter implements PaymentPort {
    @Override public void charge(double amount) { System.out.printf("[PayPal] Charged %.2f%n", amount); }
}
