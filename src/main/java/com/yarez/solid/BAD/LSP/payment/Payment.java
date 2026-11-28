package com.yarez.solid.BAD.LSP.payment;

public abstract class Payment {
    public abstract void pay(double amount);
    public abstract void refund(double amount);
}
