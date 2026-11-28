package com.yarez.solid.BAD.DIP.order;

/**
 * VIOLATES DIP: the high-level order logic creates and depends on concrete low-level classes.
 * Pain: cannot switch to PayPal or another mailer without editing this class,
 * and cannot unit-test it without really calling Stripe and SMTP.
 */
public class OrderService {
    private final StripeClient stripe = new StripeClient();
    private final SmtpMailer mailer = new SmtpMailer();

    public void checkout(String email, double amount) {
        stripe.charge(amount);
        mailer.send(email, "Payment of " + String.format("%.2f", amount) + " received");
    }
}
