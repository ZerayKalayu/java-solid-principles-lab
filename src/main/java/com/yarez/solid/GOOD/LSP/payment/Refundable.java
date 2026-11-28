package com.yarez.solid.GOOD.LSP.payment;

/** Only types that really support refunds promise it. */
public interface Refundable extends Payable {
    void refund(double amount);
}
