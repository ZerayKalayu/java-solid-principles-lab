package com.yarez.solid.GOOD.LSP.payment;

public class CardPayment implements Refundable {
    @Override public void pay(double amount) { System.out.printf("Card paid %.2f%n", amount); }
    @Override public void refund(double amount) { System.out.printf("Card refunded %.2f%n", amount); }
}
