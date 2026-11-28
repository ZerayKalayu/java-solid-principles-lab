package com.yarez.solid.BAD.ISP.gateway;

/**
 * VIOLATES ISP: one fat interface forces every gateway to implement features it may not have.
 * Pain: BankTransferGateway must stub methods with exceptions, and callers cannot tell what is safe to call.
 */
public interface PaymentGateway {
    void charge(double amount);
    void refund(double amount);
    String saveCard(String cardNumber);
    boolean verify3DS(String token);
    String generateReport();
}
