package com.yarez.solid.GOOD.SRP.checkout;

import java.util.List;

/** Only orchestrates the steps; each step is owned by its own class. */
public class OrderService {
    private final OrderValidator validator;
    private final PricingService pricing;
    private final OrderRepository repository;
    private final OrderNotifier notifier;
    private final InvoiceGenerator invoices;

    public OrderService(OrderValidator validator, PricingService pricing, OrderRepository repository,
                        OrderNotifier notifier, InvoiceGenerator invoices) {
        this.validator = validator;
        this.pricing = pricing;
        this.repository = repository;
        this.notifier = notifier;
        this.invoices = invoices;
    }

    public void placeOrder(String email, List<OrderItem> items) {
        validator.validate(email, items);
        Order order = new Order(email, items, pricing.total(items));
        repository.save(order);
        notifier.confirm(order);
        invoices.print(order);
    }
}
