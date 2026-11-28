package com.yarez.solid.GOOD.SRP.checkout;

import java.util.List;

/** Reason to change: pricing and discount rules. */
public class PricingService {
    public double total(List<OrderItem> items) {
        double total = 0;
        for (OrderItem i : items) {
            total += i.quantity() * i.unitPrice();
        }
        return total > 100 ? total * 0.90 : total;
    }
}
