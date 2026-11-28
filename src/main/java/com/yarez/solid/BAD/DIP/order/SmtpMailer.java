package com.yarez.solid.BAD.DIP.order;

public class SmtpMailer {
    public void send(String to, String message) {
        System.out.printf("[SMTP] To %s: %s%n", to, message); }
}
