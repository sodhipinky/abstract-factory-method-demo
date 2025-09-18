import factory.PaymentGateway;
import factory.PaymentGatewayFactory;
import helper.FactoryProvider;

public class Main {
    public static void main(String[] args) {
        PaymentGatewayFactory indiaPaymentFactory = FactoryProvider.getPaymentGatewayFactory("india");
        PaymentGateway paytm = indiaPaymentFactory.getPaymentGateway("paytm");
        paytm.processPayment(1000);
    }
}
