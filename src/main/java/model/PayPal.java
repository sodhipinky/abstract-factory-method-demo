package model;

import factory.PaymentGateway;

public class PayPal implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing model.PayPal payment of $" + amount);
    }
}
