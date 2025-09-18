package factory;

public interface PaymentGatewayFactory {
    PaymentGateway getPaymentGateway(String method);
}
