package com.yarez.solid.GOOD.DIP.order;

public class SmtpNotificationAdapter implements NotificationPort {
    @Override public void send(String to, String message) { System.out.printf("[SMTP] To %s: %s%n", to, message); }
}
