package com.yarez.solid.GOOD.OCP.discount;

public class StudentDiscount implements DiscountPolicy {
    @Override public String customerType() { return "STUDENT"; }
    @Override public double apply(double total) { return total * 0.90; }
}
