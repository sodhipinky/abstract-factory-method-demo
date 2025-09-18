package model;

import factory.PaymentGateway;

public class Stripe implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing model.Stripe payment of $" + amount);
    }
}
