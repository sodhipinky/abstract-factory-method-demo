import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Select a payment method: (ApplePay, Stripe, PayPal)");
        String paymentMethod = input.nextLine();

        System.out.println("Enter payment amount:");
        double amount = input.nextDouble();

        //PaymentGateway gateway = PaymentFactory.getPaymentGateway(paymentMethod);
        //gateway.processPayment(amount);
        input.close();
    }
}
