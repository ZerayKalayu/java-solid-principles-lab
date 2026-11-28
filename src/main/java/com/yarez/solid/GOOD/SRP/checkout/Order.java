package com.yarez.solid.GOOD.SRP.checkout;

import java.util.List;

public record Order(String customerEmail, List<OrderItem> items, double total) {}
