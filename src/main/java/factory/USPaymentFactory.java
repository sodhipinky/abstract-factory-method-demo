package factory;

import model.ApplePay;
import model.PayPal;
import model.Stripe;

public class USPaymentFactory implements PaymentGatewayFactory {
    public PaymentGateway getPaymentGateway(String method) {
        return switch (method.toLowerCase()) {
            case "applepay" -> new ApplePay();
            case "stripe" -> new Stripe();
            case "paypal" -> new PayPal();
            default -> throw new IllegalArgumentException("Unknown payment method: " + method);
        };
    }
}
