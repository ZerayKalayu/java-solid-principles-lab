package com.yarez.solid.GOOD.OCP.discount;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // To add SENIOR: write SeniorDiscount implements DiscountPolicy, then add ONE line here.
        DiscountCalculator calculator = new DiscountCalculator(List.of(
                new RegularDiscount(), new VipDiscount(), new StudentDiscount()));

        for (String type : List.of("REGULAR", "VIP", "STUDENT")) {
            System.out.printf("%s -> %.2f%n", type, calculator.finalPrice(type, 200.0));
        }
    }
}
