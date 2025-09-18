package model;

import factory.PaymentGateway;

public class RazorPay implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing RazorPay payment of ₹" + amount);
    }
}
