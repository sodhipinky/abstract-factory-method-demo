package factory;

import model.GooglePay;
import model.PayTM;
import model.RazorPay;

public class IndianPaymentFactory implements PaymentGatewayFactory {
    public PaymentGateway getPaymentGateway(String method) {
        return switch (method.toLowerCase()) {
            case "paytm" -> new PayTM();
            case "razorpay" -> new RazorPay();
            case "googlepay" -> new GooglePay();
            default -> throw new IllegalArgumentException("Unknown payment method: " + method);
        };
    }
}
