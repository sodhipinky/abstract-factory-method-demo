package model;

import factory.PaymentGateway;

public class PayTM implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayTM payment of ₹" + amount);
    }
}
