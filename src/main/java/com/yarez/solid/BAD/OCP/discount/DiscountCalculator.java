package com.yarez.solid.BAD.OCP.discount;

/**
 * VIOLATES OCP: every new customer type (SENIOR, EMPLOYEE, ...) means editing this method.
 * Pain: existing, tested code is modified on each requirement, so regressions creep in.
 */
public class DiscountCalculator {

    public double finalPrice(String customerType, double total) {
        if ("VIP".equals(customerType)) {
            return total * 0.80;
        } else if ("STUDENT".equals(customerType)) {
            return total * 0.90;
        } else {
            return total;
        }
    }
}
