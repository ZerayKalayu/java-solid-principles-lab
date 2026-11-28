package com.yarez.solid.GOOD.LSP.payment;

/** Accepts only Refundable, so passing a gift card is a compile-time error, not a runtime crash. */
public class RefundService {
    public void refund(Refundable payment, double amount) {
        payment.refund(amount);
    }
}
