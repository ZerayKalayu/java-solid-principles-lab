package com.yarez.solid.BAD.LSP.payment;

public class CardPayment extends Payment {
    @Override public void pay(double amount) { System.out.printf("Card paid %.2f%n", amount); }
    @Override public void refund(double amount) { System.out.printf("Card refunded %.2f%n", amount); }
}
