package com.yarez.solid.GOOD.SRP.checkout;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService(
                new OrderValidator(), new PricingService(), new OrderRepository(),
                new OrderNotifier(), new InvoiceGenerator());

        service.placeOrder("alice@example.com", List.of(
                new OrderItem("Keyboard", 1, 80.0),
                new OrderItem("Mouse", 2, 25.0)));
    }
}
