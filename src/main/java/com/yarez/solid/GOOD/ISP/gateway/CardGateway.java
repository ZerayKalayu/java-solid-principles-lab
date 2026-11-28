package com.yarez.solid.GOOD.ISP.gateway;

public class CardGateway implements Chargeable, Refundable, CardTokenizer, ThreeDSVerifier, ReportGenerator {
    @Override public void charge(double amount) { System.out.printf("[Card] Charged %.2f%n", amount); }
    @Override public void refund(double amount) { System.out.printf("[Card] Refunded %.2f%n", amount); }
    @Override public String saveCard(String cardNumber) {
        return "tok_" + cardNumber.substring(cardNumber.length() - 4);
    }
    @Override public boolean verify3DS(String token) { return token != null && !token.isBlank(); }
    @Override public String generateReport() { return "Card settlement report"; }
}
