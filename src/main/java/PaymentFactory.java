public class PaymentFactory {
    public static PaymentGateway getPaymentGateway(String paymentMethod) {
        switch (paymentMethod.toLowerCase()) {
            case "paypal":
                return new PayPal();
            case "stripe":
                return new Stripe();
            case "applepay":
                return new ApplePay();
            default:
                throw new IllegalArgumentException("Unknown payment gateway type: " + paymentMethod);
        }
    }
}