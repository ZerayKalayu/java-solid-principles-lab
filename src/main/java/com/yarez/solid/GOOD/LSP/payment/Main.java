package com.yarez.solid.GOOD.LSP.payment;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CardPayment card = new CardPayment();
        GiftCardPayment gift = new GiftCardPayment();

        for (Payable p : List.<Payable>of(card, gift)) {
            p.pay(50.0);
        }

        RefundService refunds = new RefundService();
        refunds.refund(card, 50.0);
        // refunds.refund(gift, 50.0);   // does not compile: GiftCardPayment is not Refundable
    }
}
