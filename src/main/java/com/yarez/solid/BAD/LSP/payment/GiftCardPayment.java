package com.yarez.solid.BAD.LSP.payment;

/**
 * VIOLATES LSP: a GiftCardPayment cannot stand in for a Payment because refund() throws.
 * Pain: any code that calls payment.refund(...) on a Payment can crash at runtime.
 */
public class GiftCardPayment extends Payment {
    @Override public void pay(double amount) { System.out.printf("Gift card paid %.2f%n", amount); }
    @Override public void refund(double amount) {
        throw new UnsupportedOperationException("Gift cards cannot be refunded");
    }
}
