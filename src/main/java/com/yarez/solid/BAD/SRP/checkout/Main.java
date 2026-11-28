package com.yarez.solid.BAD.SRP.checkout;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        new OrderService().placeOrder("alice@example.com", List.of(
                new OrderItem("Keyboard", 1, 80.0),
                new OrderItem("Mouse", 2, 25.0)));
    }
}
