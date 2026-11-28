package com.yarez.solid.GOOD.OCP.discount;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Closed for modification: new discounts never touch this class. */
public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();

    public DiscountCalculator(List<DiscountPolicy> policyList) {
        for (DiscountPolicy p : policyList) {
            policies.put(p.customerType(), p);
        }
    }

    public double finalPrice(String customerType, double total) {
        DiscountPolicy policy = policies.get(customerType);
        return policy == null ? total : policy.apply(total);
    }
}
