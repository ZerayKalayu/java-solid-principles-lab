package com.yarez.solid.BAD.ISP.gateway;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<PaymentGateway> gateways = List.of(new CardGateway(), new BankTransferGateway());

        for (PaymentGateway g : gateways) {
            g.charge(100.0);
            try {
                g.refund(100.0);
            } catch (UnsupportedOperationException e) {
                System.out.println("CRASH: " + e.getMessage());
            }
        }
    }
}
