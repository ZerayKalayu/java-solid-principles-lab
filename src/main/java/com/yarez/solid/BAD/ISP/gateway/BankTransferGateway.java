package com.yarez.solid.BAD.ISP.gateway;

public class BankTransferGateway implements PaymentGateway {
    @Override public void charge(double amount) { System.out.printf("[Bank] Transferred %.2f%n", amount); }
    @Override public void refund(double amount) { throw new UnsupportedOperationException("Bank transfer: no refund"); }
    @Override public String saveCard(String cardNumber) { throw new UnsupportedOperationException("Bank transfer: no cards"); }
    @Override public boolean verify3DS(String token) { throw new UnsupportedOperationException("Bank transfer: no 3DS"); }
    @Override public String generateReport() { throw new UnsupportedOperationException("Bank transfer: no report"); }
}
