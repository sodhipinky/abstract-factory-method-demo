package model;

import factory.PaymentGateway;

public class GooglePay implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Google Pay payment of ₹" + amount);
    }
}
