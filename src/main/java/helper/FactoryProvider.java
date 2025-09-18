package helper;

import factory.PaymentGatewayFactory;

public class FactoryProvider {
    public static PaymentGatewayFactory getPaymentGatewayFactory(String region) {
        {
            return switch (region.toLowerCase()) {
                case "india" -> new factory.IndianPaymentFactory();
                case "us" -> new factory.USPaymentFactory();
                default -> throw new IllegalArgumentException("Unknown region: " + region);
            };
        }
    }
}
