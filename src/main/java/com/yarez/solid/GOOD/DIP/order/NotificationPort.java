package com.yarez.solid.GOOD.DIP.order;

public interface NotificationPort {
    void send(String to, String message);
}
