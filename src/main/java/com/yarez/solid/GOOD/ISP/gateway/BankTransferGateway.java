package com.yarez.solid.GOOD.ISP.gateway;

/** Implements only what a bank transfer really does. */
public class BankTransferGateway implements Chargeable {
    @Override public void charge(double amount) { System.out.printf("[Bank] Transferred %.2f%n", amount); }
}
