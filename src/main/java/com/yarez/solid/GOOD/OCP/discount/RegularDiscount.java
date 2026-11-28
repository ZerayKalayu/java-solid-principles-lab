package com.yarez.solid.GOOD.OCP.discount;

public class RegularDiscount implements DiscountPolicy {
    @Override public String customerType() { return "REGULAR"; }
    @Override public double apply(double total) { return total; }
}
