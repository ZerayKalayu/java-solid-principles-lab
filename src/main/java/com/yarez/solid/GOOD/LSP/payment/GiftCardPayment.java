package com.yarez.solid.GOOD.LSP.payment;

public class GiftCardPayment implements Payable {
    @Override public void pay(double amount) { System.out.printf("Gift card paid %.2f%n", amount); }
}
