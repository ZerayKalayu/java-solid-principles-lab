package com.yarez.solid.BAD.DIP.order;

public class Main {
    public static void main(String[] args) {
        new OrderService().checkout("alice@example.com", 120.0);
    }
}
