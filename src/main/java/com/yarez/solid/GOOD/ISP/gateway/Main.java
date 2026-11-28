package com.yarez.solid.GOOD.ISP.gateway;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CardGateway card = new CardGateway();
        BankTransferGateway bank = new BankTransferGateway();

        // Callers depend only on the capability they need.
        for (Chargeable c : List.<Chargeable>of(card, bank)) {
            c.charge(100.0);
        }

        Refundable refundable = card;
        refundable.refund(100.0);
        // Refundable r = bank;   // does not compile: bank transfer is not refundable
    }
}
