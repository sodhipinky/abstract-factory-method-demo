package model;

import factory.PaymentGateway;

public class ApplePay implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Apple Pay payment of $" + amount);
    }
}
