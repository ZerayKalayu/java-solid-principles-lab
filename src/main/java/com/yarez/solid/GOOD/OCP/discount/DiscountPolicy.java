package com.yarez.solid.GOOD.OCP.discount;

public interface DiscountPolicy {
    String customerType();
    double apply(double total);
}
