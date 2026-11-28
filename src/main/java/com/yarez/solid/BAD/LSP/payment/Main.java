package com.yarez.solid.BAD.LSP.payment;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Payment> payments = List.of(new CardPayment(), new GiftCardPayment());

        for (Payment p : payments) {
            p.pay(50.0);
            try {
                p.refund(50.0);
            } catch (UnsupportedOperationException e) {
                System.out.println("CRASH: " + e.getMessage());
            }
        }
    }
}
