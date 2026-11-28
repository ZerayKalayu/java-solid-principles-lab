package com.yarez.solid.GOOD.OCP.discount;

public class VipDiscount implements DiscountPolicy {
    @Override public String customerType() { return "VIP"; }
    @Override public double apply(double total) { return total * 0.80; }
}
