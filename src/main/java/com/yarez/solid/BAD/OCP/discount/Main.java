package com.yarez.solid.BAD.OCP.discount;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        for (String type : List.of("REGULAR", "VIP", "STUDENT")) {
            System.out.printf("%s -> %.2f%n", type, calculator.finalPrice(type, 200.0));
        }
    }
}
